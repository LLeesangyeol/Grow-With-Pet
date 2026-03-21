export function MyPageScreen({
  currentUser,
  currentPet,
  userForm,
  onUserFormChange,
  onUserUpdate,
  passwordForm,
  onPasswordFormChange,
  onPasswordChange,
  petForm,
  onPetFormChange,
  onPetUpdate,
  feedback,
  onDeleteAccount,
  onLogout,
  onBack,
  loading,
}) {
  return (
    <section className="screen screen-mypage">
      <div className="top-actions">
        <div>
          <p className="eyebrow">My Page</p>
          <h1>{currentUser.nickname}님의 관리 페이지</h1>
          <p className="hero-copy__text hero-copy__text--home">
            개인정보, 비밀번호, 펫 정보를 한 곳에서 관리할 수 있습니다.
          </p>
        </div>
        <button className="ghost-button" type="button" onClick={onBack}>
          메인으로 돌아가기
        </button>
      </div>

      <div className="mypage-grid">
        <section className="mypage-card">
          <h2>사용자 개인정보</h2>
          <div className="info-card">
            <span>아이디</span>
            <strong>{currentUser.userId}</strong>
          </div>
          <form className="form-stack" onSubmit={onUserUpdate}>
            <label className="field">
              <span>닉네임</span>
              <input name="nickname" value={userForm.nickname} onChange={onUserFormChange} />
            </label>
            <label className="field">
              <span>이메일</span>
              <input name="email" type="email" value={userForm.email} onChange={onUserFormChange} />
            </label>
            <button className="primary-button" type="submit" disabled={loading}>
              정보 수정
            </button>
          </form>
        </section>

        <section className="mypage-card">
          <h2>비밀번호 변경</h2>
          <form className="form-stack" onSubmit={onPasswordChange}>
            <label className="field">
              <span>현재 비밀번호</span>
              <input
                name="oldPassword"
                type="password"
                value={passwordForm.oldPassword}
                onChange={onPasswordFormChange}
              />
            </label>
            <label className="field">
              <span>새 비밀번호</span>
              <input
                name="newPassword"
                type="password"
                value={passwordForm.newPassword}
                onChange={onPasswordFormChange}
              />
            </label>
            <button className="secondary-button" type="submit" disabled={loading}>
              비밀번호 변경
            </button>
          </form>
        </section>

        <section className="mypage-card">
          <h2>펫 정보 변경</h2>
          {currentPet ? (
            <form className="form-stack" onSubmit={onPetUpdate}>
              <div className="info-card">
                <span>현재 펫 종류</span>
                <strong>{currentPet.label}</strong>
              </div>
              <label className="field">
                <span>펫 이름</span>
                <input name="petName" value={petForm.petName} onChange={onPetFormChange} />
              </label>
              <label className="field">
                <span>펫 타입</span>
                <select name="petType" value={petForm.petType} onChange={onPetFormChange} className="select-field">
                  <option value="pig">pig</option>
                  <option value="dog">dog</option>
                  <option value="cat">cat</option>
                  <option value="bird">bird</option>
                </select>
              </label>
              <button className="secondary-button" type="submit" disabled={loading}>
                펫 정보 변경
              </button>
            </form>
          ) : (
            <div className="notice info">아직 등록된 펫이 없어 변경할 정보가 없습니다.</div>
          )}
        </section>

        <section className="mypage-card mypage-card--danger">
          <h2>계정 관리</h2>
          <div className="form-stack">
            <button className="ghost-button" type="button" onClick={onLogout}>
              로그아웃
            </button>
            <button className="danger-button" type="button" onClick={onDeleteAccount} disabled={loading}>
              회원탈퇴
            </button>
          </div>
        </section>
      </div>

      {feedback ? <div className={`notice notice--floating ${feedback.type}`}>{feedback.text}</div> : null}
    </section>
  )
}
