export function AuthScreen({
  loginForm,
  onLoginFormChange,
  onLogin,
  onShowSignup,
  authMessage,
  loading,
}) {
  return (
    <section className="screen screen-auth">
      <div className="hero-copy">
        <p className="eyebrow">나만의 반려동물과 함께하는 성장 일기</p>
        <h1>Grow With Pet</h1>
        {/* <p className="hero-copy__text">
          로그인과 회원가입은 실제 백엔드 API와 연결되어 있습니다. DB에 저장된 아이디와 비밀번호로
          접속하고, 로그인 후 서버의 펫 보유 상태에 따라 화면이 달라집니다.
        </p> */}
      </div>

      <div className="auth-card">
        <div className="auth-card__tabs">
          <button className="pill pill--active" type="button">
            로그인
          </button>
          <button className="pill" type="button" onClick={onShowSignup}>
            회원가입
          </button>
          <button className="pill" type="button" disabled>
            아이디 찾기
          </button>
          <button className="pill" type="button" disabled>
            비밀번호 찾기
          </button>
        </div>

        <form className="form-stack" onSubmit={onLogin}>
          <label className="field">
            <span>아이디</span>
            <input
              name="loginId"
              placeholder="아이디 입력"
              value={loginForm.loginId}
              onChange={onLoginFormChange}
            />
          </label>
          <label className="field">
            <span>비밀번호</span>
            <input
              name="password"
              type="password"
              placeholder="비밀번호 입력"
              value={loginForm.password}
              onChange={onLoginFormChange}
            />
          </label>

          {authMessage ? <div className={`notice ${authMessage.type}`}>{authMessage.text}</div> : null}

          <button className="primary-button" type="submit" disabled={loading}>
            {loading ? '로그인 확인 중...' : '로그인하기'}
          </button>
        </form>

        <div className="helper-panel">
          <div className="helper-panel__header">
            <strong>안내</strong>
            <span>현재 백엔드에는 아이디 찾기/비밀번호 찾기 API가 없어 로그인과 회원가입만 연결했습니다.</span>
          </div>
        </div>
      </div>
    </section>
  )
}
