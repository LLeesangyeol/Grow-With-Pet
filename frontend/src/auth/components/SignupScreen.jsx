export function SignupScreen({
  signupForm,
  onSignupFormChange,
  onSignup,
  onBackToAuth,
  signupMessage,
  loading,
}) {
  return (
    <section className="screen screen-signup">
      <div className="signup-shell">
        <div className="hero-copy hero-copy--compact">
          
          
        </div>

        <div className="auth-card auth-card--signup">
          <div className="auth-card__tabs">
            <button className="pill pill--active" type="button">
              회원가입
            </button>
            <button className="pill" type="button" onClick={onBackToAuth}>
              로그인으로 돌아가기
            </button>
          </div>

          <form className="form-stack" onSubmit={onSignup}>
            <label className="field">
              <span>아이디</span>
              <input
                name="loginId"
                placeholder="아이디"
                value={signupForm.loginId}
                onChange={onSignupFormChange}
              />
            </label>
            <label className="field">
              <span>닉네임</span>
              <input
                name="username"
                placeholder="닉네임"
                value={signupForm.username}
                onChange={onSignupFormChange}
              />
            </label>
            
            <label className="field">
              <span>이메일</span>
              <input
                name="email"
                type="email"
                placeholder="example@email.com"
                value={signupForm.email}
                onChange={onSignupFormChange}
              />
            </label>
            <label className="field">
              <span>비밀번호</span>
              <input
                name="password"
                type="password"
                placeholder="비밀번호"
                value={signupForm.password}
                onChange={onSignupFormChange}
              />
            </label>
            <label className="field">
              <span>비밀번호 확인</span>
              <input
                name="confirmPassword"
                type="password"
                placeholder="비밀번호를 다시 입력하세요"
                value={signupForm.confirmPassword}
                onChange={onSignupFormChange}
              />
            </label>

            {signupMessage ? <div className={`notice ${signupMessage.type}`}>{signupMessage.text}</div> : null}

            <button className="primary-button" type="submit" disabled={loading}>
              {loading ? '가입 처리 중...' : '회원가입 완료'}
            </button>
          </form>
        </div>
      </div>
    </section>
  )
}
