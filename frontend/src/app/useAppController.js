import { useEffect, useMemo, useRef, useState } from 'react'
import { PETS, getPetById, getPetByServerType } from '../data/pets'
import { requestJson } from '../shared/api'
import { readSession, writeSession } from '../shared/session'

const DEFAULT_LOGIN_FORM = { loginId: '', password: '' }
const DEFAULT_SIGNUP_FORM = { username: '', loginId: '', email: '', password: '', confirmPassword: '' }
const DEFAULT_PASSWORD_FORM = { oldPassword: '', newPassword: '' }

function buildSessionFromLogin(loginResponse) {
  return {
    userId: loginResponse.userId,
    email: loginResponse.email,
    nickname: loginResponse.nickname,
    token: loginResponse.token ?? null,
    serverPet: null,
  }
}

function getFeedbackMessage(error, fallbackText) {
  if (error.status === 409) return '중복된 데이터가 있어 요청을 처리하지 못했습니다.'
  if (error.status === 401) return '인증 정보가 올바르지 않습니다.'
  if (error.status === 404) return '대상을 찾지 못했습니다.'
  if (error.status === 500) return '백엔드 또는 DB 연결 상태를 확인해주세요.'
  return fallbackText
}

export function useAppController() {
  const initialSession = useRef(readSession()).current
  const [view, setView] = useState(initialSession ? 'home' : 'auth')
  const [currentUser, setCurrentUser] = useState(initialSession)
  const [loginForm, setLoginForm] = useState(DEFAULT_LOGIN_FORM)
  const [signupForm, setSignupForm] = useState(DEFAULT_SIGNUP_FORM)
  const [authMessage, setAuthMessage] = useState(null)
  const [signupMessage, setSignupMessage] = useState(null)
  const [selectionMessage, setSelectionMessage] = useState(null)
  const [feedback, setFeedback] = useState(null)
  const [loading, setLoading] = useState(false)
  const [selectLoading, setSelectLoading] = useState(false)
  const [selectedPetId, setSelectedPetId] = useState(PETS[0].id)
  const [petNickname, setPetNickname] = useState(PETS[0].defaultName)
  const [userForm, setUserForm] = useState({ nickname: initialSession?.nickname ?? '', email: initialSession?.email ?? '' })
  const [passwordForm, setPasswordForm] = useState(DEFAULT_PASSWORD_FORM)
  const [petForm, setPetForm] = useState({ petName: '', petType: 'cat' })

  useEffect(() => {
    async function hydrateSession() {
      if (!initialSession?.userId) return

      try {
        const petsResponse = await requestJson(`/api/pets/${initialSession.userId}`)
        const serverPet = petsResponse?.pets?.[0] ?? null
        const nextUser = { ...initialSession, serverPet }

        setCurrentUser(nextUser)
        setUserForm({ nickname: nextUser.nickname, email: nextUser.email })

        if (serverPet) {
          setSelectedPetId(getPetByServerType(serverPet.petType).id)
          setPetNickname(serverPet.petName)
          setPetForm({ petName: serverPet.petName, petType: serverPet.petType })
          writeSession(nextUser)
        }
      } catch {
        writeSession(null)
        setCurrentUser(null)
        setView('auth')
      }
    }

    hydrateSession()
  }, [initialSession])

  const selectedPet = useMemo(() => getPetById(selectedPetId), [selectedPetId])
  const currentPet = currentUser?.serverPet ? getPetByServerType(currentUser.serverPet.petType) : selectedPet
  const hasPet = Boolean(currentUser?.serverPet)

  const handleLoginFormChange = (event) => {
    const { name, value } = event.target
    setLoginForm((current) => ({ ...current, [name]: value }))
  }

  const handleSignupFormChange = (event) => {
    const { name, value } = event.target
    setSignupForm((current) => ({ ...current, [name]: value }))
  }

  const handleUserFormChange = (event) => {
    const { name, value } = event.target
    setUserForm((current) => ({ ...current, [name]: value }))
  }

  const handlePasswordFormChange = (event) => {
    const { name, value } = event.target
    setPasswordForm((current) => ({ ...current, [name]: value }))
  }

  const handlePetFormChange = (event) => {
    const { name, value } = event.target
    setPetForm((current) => ({ ...current, [name]: value }))
  }

  const handleLogin = async (event) => {
    event.preventDefault()
    setLoading(true)
    setAuthMessage(null)
    setSelectionMessage(null)

    try {
      if (!loginForm.loginId.trim()) {
        setAuthMessage({ type: 'error', text: '로그인 실패: 아이디를 입력해주세요.' })
        return
      }

      if (!loginForm.password.trim()) {
        setAuthMessage({ type: 'error', text: '로그인 실패: 비밀번호를 입력해주세요.' })
        return
      }

      const loginResponse = await requestJson('/api/auth/login', {
        method: 'POST',
        body: JSON.stringify({
          userId: loginForm.loginId.trim(),
          userPassword: loginForm.password,
        }),
      })

      const session = buildSessionFromLogin(loginResponse)
      const petsResponse = await requestJson(`/api/pets/${session.userId}`)
      const serverPet = petsResponse?.pets?.[0] ?? null
      const nextUser = { ...session, serverPet }

      setCurrentUser(nextUser)
      setView('home')
      setLoginForm(DEFAULT_LOGIN_FORM)
      setUserForm({ nickname: nextUser.nickname, email: nextUser.email })
      setSelectedPetId(serverPet ? getPetByServerType(serverPet.petType).id : PETS[0].id)
      setPetNickname(serverPet ? serverPet.petName : PETS[0].defaultName)
      setPetForm({
        petName: serverPet ? serverPet.petName : PETS[0].defaultName,
        petType: serverPet ? serverPet.petType : 'cat',
      })
      writeSession(nextUser)
      setAuthMessage({
        type: 'success',
        text: serverPet
          ? `${session.nickname}님, 로그인에 성공했습니다.`
          : `${session.nickname}님, 로그인에 성공했습니다. 이제 반려동물을 선택해주세요.`,
      })
    } catch (error) {
      setAuthMessage({
        type: 'error',
        text:
          error.status === 401
            ? '로그인 실패: 아이디 또는 비밀번호가 올바르지 않습니다.'
            : getFeedbackMessage(error, '로그인 실패: 서버에 연결하지 못했습니다.'),
      })
    } finally {
      setLoading(false)
    }
  }

  const handleSignup = async (event) => {
    event.preventDefault()
    setLoading(true)
    setSignupMessage(null)

    try {
      if (
        !signupForm.username.trim() ||
        !signupForm.loginId.trim() ||
        !signupForm.email.trim() ||
        !signupForm.password.trim() ||
        !signupForm.confirmPassword.trim()
      ) {
        setSignupMessage({ type: 'error', text: '모든 항목을 입력해주세요.' })
        return
      }

      if (signupForm.password.length < 4) {
        setSignupMessage({ type: 'error', text: '비밀번호는 4자 이상으로 입력해주세요.' })
        return
      }

      if (signupForm.password !== signupForm.confirmPassword) {
        setSignupMessage({ type: 'error', text: '비밀번호 확인이 일치하지 않습니다.' })
        return
      }

      await requestJson('/api/auth/users', {
        method: 'POST',
        body: JSON.stringify({
          userId: signupForm.loginId.trim(),
          email: signupForm.email.trim(),
          userPassword: signupForm.password,
          nickname: signupForm.username.trim(),
        }),
      })

      setSignupForm(DEFAULT_SIGNUP_FORM)
      setSignupMessage({ type: 'success', text: '회원가입이 완료되었습니다. 메인 로그인 화면으로 돌아갑니다.' })
      setAuthMessage({ type: 'success', text: '계정이 등록되었습니다. 방금 만든 정보로 로그인해주세요.' })
      setView('auth')
    } catch (error) {
      setSignupMessage({ type: 'error', text: getFeedbackMessage(error, '회원가입 실패: 서버에 연결하지 못했습니다.') })
    } finally {
      setLoading(false)
    }
  }

  const handleCyclePet = (direction) => {
    if (hasPet) return
    const currentIndex = PETS.findIndex((pet) => pet.id === selectedPetId)
    const nextIndex = (currentIndex + direction + PETS.length) % PETS.length
    const nextPet = PETS[nextIndex]
    setSelectedPetId(nextPet.id)
    setPetNickname(nextPet.defaultName)
    setSelectionMessage(null)
  }

  const handleSelectPet = async () => {
    if (!currentUser || hasPet) return

    setSelectLoading(true)
    setSelectionMessage(null)

    try {
      const createdPet = await requestJson('/api/pets', {
        method: 'POST',
        headers: {
          'X-User-Id': currentUser.userId,
        },
        body: JSON.stringify({
          petName: petNickname.trim() || selectedPet.defaultName,
          petType: selectedPet.serverPetType,
        }),
      })

      const serverPet = {
        petId: createdPet.petId,
        petName: createdPet.petName,
        petType: createdPet.petType,
        level: createdPet.level,
        health: createdPet.health,
        happiness: createdPet.happiness,
        hunger: createdPet.hunger,
      }

      const nextUser = { ...currentUser, serverPet }
      setCurrentUser(nextUser)
      setPetNickname(serverPet.petName)
      setPetForm({ petName: serverPet.petName, petType: serverPet.petType })
      writeSession(nextUser)
      setSelectionMessage({ type: 'success', text: '반려동물이 서버에 등록되었습니다.' })
    } catch (error) {
      setSelectionMessage({ type: 'error', text: getFeedbackMessage(error, '펫 생성 실패: 서버에 반영하지 못했습니다.') })
    } finally {
      setSelectLoading(false)
    }
  }

  const handleUserUpdate = async (event) => {
    event.preventDefault()
    if (!currentUser) return
    setLoading(true)

    try {
      const updated = await requestJson(`/api/info/users/${currentUser.userId}`, {
        method: 'PUT',
        body: JSON.stringify({
          email: userForm.email.trim(),
          nickname: userForm.nickname.trim(),
        }),
      })

      const nextUser = { ...currentUser, email: updated.email, nickname: updated.nickname }
      setCurrentUser(nextUser)
      writeSession(nextUser)
      setFeedback({ type: 'success', text: '사용자 정보가 수정되었습니다.' })
    } catch (error) {
      setFeedback({ type: 'error', text: getFeedbackMessage(error, '사용자 정보 수정에 실패했습니다.') })
    } finally {
      setLoading(false)
    }
  }

  const handlePasswordChange = async (event) => {
    event.preventDefault()
    if (!currentUser) return
    setLoading(true)

    try {
      await requestJson(`/api/info/users/${currentUser.userId}/password`, {
        method: 'PATCH',
        body: JSON.stringify(passwordForm),
      })
      setPasswordForm(DEFAULT_PASSWORD_FORM)
      setFeedback({ type: 'success', text: '비밀번호가 변경되었습니다.' })
    } catch (error) {
      setFeedback({ type: 'error', text: getFeedbackMessage(error, '비밀번호 변경에 실패했습니다.') })
    } finally {
      setLoading(false)
    }
  }

  const handlePetUpdate = async (event) => {
    event.preventDefault()
    if (!currentUser?.serverPet) return
    setLoading(true)

    try {
      const updated = await requestJson(`/api/pets/${currentUser.serverPet.petId}`, {
        method: 'PUT',
        body: JSON.stringify({
          petName: petForm.petName.trim(),
          petType: petForm.petType,
        }),
      })

      const nextServerPet = {
        ...currentUser.serverPet,
        petName: updated.petName,
        petType: updated.petType,
      }

      const nextUser = { ...currentUser, serverPet: nextServerPet }
      setCurrentUser(nextUser)
      setSelectedPetId(getPetByServerType(updated.petType).id)
      setPetNickname(updated.petName)
      writeSession(nextUser)
      setFeedback({ type: 'success', text: '펫 정보가 수정되었습니다.' })
    } catch (error) {
      setFeedback({ type: 'error', text: getFeedbackMessage(error, '펫 정보 수정에 실패했습니다.') })
    } finally {
      setLoading(false)
    }
  }

  const handleDeleteAccount = async () => {
    if (!currentUser) return
    const approved = window.confirm('정말로 회원탈퇴하시겠습니까? 이 작업은 되돌릴 수 없습니다.')
    if (!approved) return

    setLoading(true)
    try {
      await requestJson(`/api/info/users/${currentUser.userId}`, { method: 'DELETE' })
      writeSession(null)
      setCurrentUser(null)
      setView('auth')
      setFeedback(null)
      setAuthMessage({ type: 'info', text: '회원탈퇴가 완료되었습니다.' })
    } catch (error) {
      setFeedback({ type: 'error', text: getFeedbackMessage(error, '회원탈퇴 처리에 실패했습니다.') })
    } finally {
      setLoading(false)
    }
  }

  const handleLogout = async () => {
    if (currentUser?.userId) {
      try {
        await requestJson('/api/auth/logout', {
          method: 'POST',
          body: JSON.stringify({ userId: currentUser.userId }),
        })
      } catch {
        // Local logout still proceeds.
      }
    }

    writeSession(null)
    setCurrentUser(null)
    setView('auth')
    setSelectedPetId(PETS[0].id)
    setPetNickname(PETS[0].defaultName)
    setPetForm({ petName: '', petType: 'cat' })
    setFeedback(null)
    setSelectionMessage(null)
    setAuthMessage({ type: 'info', text: '로그아웃되었습니다.' })
  }

  const openMyPage = () => {
    if (!currentUser) return
    setFeedback(null)
    setUserForm({ nickname: currentUser.nickname, email: currentUser.email })
    setPetForm({
      petName: currentUser.serverPet?.petName ?? '',
      petType: currentUser.serverPet?.petType ?? 'cat',
    })
    setView('mypage')
  }

  const goHome = () => setView('home')

  return {
    view,
    currentUser,
    loginForm,
    signupForm,
    authMessage,
    signupMessage,
    selectionMessage,
    feedback,
    loading,
    selectLoading,
    selectedPetIndex: PETS.findIndex((pet) => pet.id === selectedPetId),
    totalPets: PETS.length,
    petNickname,
    userForm,
    passwordForm,
    petForm,
    currentPet,
    handleLoginFormChange,
    handleSignupFormChange,
    handleUserFormChange,
    handlePasswordFormChange,
    handlePetFormChange,
    handleLogin,
    handleSignup,
    handleCyclePet,
    handleSelectPet,
    handleUserUpdate,
    handlePasswordChange,
    handlePetUpdate,
    handleDeleteAccount,
    handleLogout,
    setPetNickname,
    showSignup: () => {
      setSignupMessage(null)
      setView('signup')
    },
    backToAuth: () => {
      setSignupMessage(null)
      setView('auth')
    },
    openMyPage,
    goHome,
  }
}
