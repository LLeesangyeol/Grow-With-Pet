const BACKGROUND_VIDEO = {
  title: 'Lofi Girl radio',
  url: 'https://www.youtube.com/watch?v=jfKfPfyJRdk',
  embed:
    'https://www.youtube-nocookie.com/embed/jfKfPfyJRdk?autoplay=1&mute=1&controls=0&loop=1&playlist=jfKfPfyJRdk&playsinline=1&modestbranding=1&rel=0',
}

export function BackgroundVideo() {
  return (
    <>
      <div className="backdrop-shell" aria-hidden="true">
        <iframe
          className="backdrop-video"
          src={BACKGROUND_VIDEO.embed}
          title={BACKGROUND_VIDEO.title}
          allow="autoplay; encrypted-media; picture-in-picture"
        />
        <div className="backdrop-blur" />
        <div className="backdrop-gradient" />
      </div>
      <div className="noise-layer" />
      <div className="source-badge">
        배경 영상: <a href={BACKGROUND_VIDEO.url}>YouTube</a>
      </div>
    </>
  )
}
