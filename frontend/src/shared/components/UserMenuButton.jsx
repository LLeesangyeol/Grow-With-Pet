export function UserMenuButton({ label, onClick }) {
  const initial = label?.trim()?.[0] ?? 'U'

  return (
    <button className="user-menu-button" type="button" onClick={onClick} aria-label="마이페이지 열기">
      <span className="user-menu-button__avatar">{initial}</span>
    </button>
  )
}
