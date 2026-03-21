export function PetSummaryPanel({
  currentUser,
  currentPet,
  hasPet,
  petNickname,
  onPetNicknameChange,
  onSelectPet,
  selectionMessage,
  selectLoading,
}) {
  return (
    
    <aside className="summary-panel">
      
      <p className="eyebrow eyebrow--small">Live Panel</p>
      {/* <p className="side-panel__lead">
        {hasPet
          ? '현재 함께하는 반려동물 정보입니다. 능력치는 이제 게임을 진행하면서 0부터 쌓이게 됩니다.'
          : '반려동물 이름을 정하고 서버에 등록해주세요. 성장 수치는 선택 후부터 차근차근 올라갑니다.'}
      </p> */}
      <label className="field field--drawer">
        <span>펫 이름</span>
        <input
          value={petNickname}
          onChange={(event) => onPetNicknameChange(event.target.value)}
          disabled={hasPet}
          placeholder="반려동물 이름을 입력하세요"
        />
      </label>
      <br></br>
      <br></br>

      <div className="info-card">
        <span>사용자 이름</span>
        <strong>{currentUser.nickname}</strong>
      </div>

      {/* <div className="info-card">
        <span>로그인 아이디</span>
        <strong>{currentUser.userId}</strong>
      </div> */}

      <div className="info-card">
        <span>펫 종류</span>
        <strong>{currentPet.label}</strong>
      </div>


      {/* <div className="info-card info-card--stack">
        <span>성장 상태</span>
        <strong>{hasPet ? '이제부터 함께 키워가요' : '선택 후 0부터 시작'}</strong>
      </div> */}

      <p className="pet-description">{currentPet.description}</p>

      {selectionMessage ? <div className={`notice ${selectionMessage.type}`}>{selectionMessage.text}</div> : null}

      {/* {hasPet ? (
        <div className="notice info">이미 서버에 반려동물이 등록되어 다시 고를 수 없습니다.</div>
      ) : (
        <button
          className="primary-button"
          type="button"
          onClick={onSelectPet}
          disabled={selectLoading || !currentPet.selectable}
        >
          {selectLoading
            ? '서버에 등록 중...'
            : currentPet.selectable
              ? '이 펫과 함께 시작하기'
              : '현재 서버에서 선택 불가'}
        </button>
      )} */}
    </aside>
  )
}
