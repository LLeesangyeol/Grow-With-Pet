import { normalizePetStats } from '../../data/pets'
import { UserMenuButton } from '../../shared/components/UserMenuButton'
import { PetViewer } from './PetViewer'
import { PetSummaryPanel } from './PetSummaryPanel'

export function HomeScreen({
  currentUser,
  currentPet,
  selectedPetIndex,
  totalPets,
  onCyclePet,
  petNickname,
  onPetNicknameChange,
  onSelectPet,
  selectionMessage,
  selectLoading,
  onOpenMyPage,
}) {
  const hasPet = Boolean(currentUser.serverPet)
  const activePet = hasPet ? normalizePetStats(currentUser.serverPet) : currentPet

  return (
    <section className="screen screen-home">
      <div className="top-actions top-actions--with-icon">
        <div>
          <p className="eyebrow">Pet Lobby</p>
          <h1>{hasPet ? `${currentUser.nickname}님의 반려동물` : '당신의 반려동물을 고르세요!'}</h1>
          <p className="hero-copy__text hero-copy__text--home">
            {hasPet
              ? `${currentUser.serverPet.petName}와 함께 메인 화면을 시작합니다.`
              : '로그인한 계정에 등록된 펫이 없어서 선택 화면을 보여주고 있습니다.'}
          </p>
        </div>
        <UserMenuButton label={currentUser.nickname} onClick={onOpenMyPage} />
      </div>

      <div className="home-grid">
        <div className="showcase-layout showcase-layout--static">
          <div className="showcase-card">
            {!hasPet ? (
              <div className="showcase-card__nav">
                <button className="catalog-button" type="button" onClick={() => onCyclePet(-1)}>
                  이전
                </button>
                <span>
                  {selectedPetIndex + 1} / {totalPets}
                </span>
                <button className="catalog-button" type="button" onClick={() => onCyclePet(1)}>
                  다음
                </button>
              </div>
            ) : null}

            <PetViewer pet={activePet} locked={hasPet} onCycle={onCyclePet} />
          </div>
        </div>

        <PetSummaryPanel
          currentUser={currentUser}
          currentPet={activePet}
          hasPet={hasPet}
          petNickname={petNickname}
          onPetNicknameChange={onPetNicknameChange}
          onSelectPet={onSelectPet}
          selectionMessage={selectionMessage}
          selectLoading={selectLoading}
        />
      </div>
    </section>
  )
}
