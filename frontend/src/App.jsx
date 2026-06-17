import './App.css'
import { useAppController } from './app/useAppController'
import { AuthScreen } from './auth/components/AuthScreen'
import { SignupScreen } from './auth/components/SignupScreen'
import { HomeScreen } from './pet/components/HomeScreen'
import { MyPageScreen } from './user/components/MyPageScreen'
import { BackgroundVideo } from './shared/components/BackgroundVideo'

function App() {
  const app = useAppController()

  return (
    <div className="app-shell">
      <BackgroundVideo />

      {app.view === 'auth' ? (
        <AuthScreen
          loginForm={app.loginForm}
          onLoginFormChange={app.handleLoginFormChange}
          onLogin={app.handleLogin}
          onShowSignup={app.showSignup}
          authMessage={app.authMessage}
          loading={app.loading}
        />
      ) : null}

      {app.view === 'signup' ? (
        <SignupScreen
          signupForm={app.signupForm}
          onSignupFormChange={app.handleSignupFormChange}
          onSignup={app.handleSignup}
          onBackToAuth={app.backToAuth}
          signupMessage={app.signupMessage}
          loading={app.loading}
        />
      ) : null}

      {app.view === 'home' && app.currentUser ? (
        <HomeScreen
          currentUser={app.currentUser}
          currentPet={app.currentPet}
          selectedPetIndex={app.selectedPetIndex}
          totalPets={app.totalPets}
          onCyclePet={app.handleCyclePet}
          petNickname={app.petNickname}
          onPetNicknameChange={app.setPetNickname}
          onSelectPet={app.handleSelectPet}
          selectionMessage={app.selectionMessage}
          selectLoading={app.selectLoading}
          onOpenMyPage={app.openMyPage}
        />
      ) : null}

      {app.view === 'mypage' && app.currentUser ? (
        <MyPageScreen
          currentUser={app.currentUser}
          currentPet={app.currentUser.serverPet ? app.currentPet : null}
          userForm={app.userForm}
          onUserFormChange={app.handleUserFormChange}
          onUserUpdate={app.handleUserUpdate}
          passwordForm={app.passwordForm}
          onPasswordFormChange={app.handlePasswordFormChange}
          onPasswordChange={app.handlePasswordChange}
          petForm={app.petForm}
          onPetFormChange={app.handlePetFormChange}
          onPetUpdate={app.handlePetUpdate}
          feedback={app.feedback}
          onDeleteAccount={app.handleDeleteAccount}
          onLogout={app.handleLogout}
          onBack={app.goHome}
          loading={app.loading}
        />
      ) : null}
    </div>
  )
}

export default App
