import { Suspense, useRef } from 'react'
import { Canvas } from '@react-three/fiber'
import { Environment, PresentationControls } from '@react-three/drei'
import { PetModel } from './PetModel'

export function PetViewer({ pet, locked, onCycle }) {
  const dragState = useRef({ dragging: false, startX: 0, moved: false })

  const handlePointerDown = (event) => {
    if (locked || event.button !== 2) return
    dragState.current = { dragging: true, startX: event.clientX, moved: false }
  }

  const handlePointerMove = (event) => {
    if (locked || !dragState.current.dragging) return
    const delta = event.clientX - dragState.current.startX
    if (Math.abs(delta) < 70 || dragState.current.moved) return
    dragState.current.moved = true
    onCycle(delta > 0 ? -1 : 1)
  }

  const stopDrag = () => {
    dragState.current = { dragging: false, startX: 0, moved: false }
  }

  return (
    <div
      className={`pet-viewer ${locked ? 'pet-viewer--locked' : ''}`}
      onContextMenu={(event) => event.preventDefault()}
      onPointerDown={handlePointerDown}
      onPointerMove={handlePointerMove}
      onPointerUp={stopDrag}
      onPointerLeave={stopDrag}
    >
      <Canvas camera={{ position: [0, 1.25, 9.2], fov: 34 }} shadows>
        <color attach="background" args={['#0f1328']} />
        <fog attach="fog" args={['#0f1328', 8, 16]} />
        <ambientLight intensity={1.3} />
        <directionalLight
          position={[5, 7, 4]}
          intensity={2.6}
          castShadow
          shadow-mapSize-width={1024}
          shadow-mapSize-height={1024}
        />
        <spotLight position={[-6, 7, 5]} intensity={1.8} angle={0.4} penumbra={0.5} />
        <Suspense fallback={null}>
          <PresentationControls
            enabled={!locked}
            global
            polar={[-0.15, 0.25]}
            azimuth={[-0.7, 0.7]}
            speed={1.4}
          >
            <PetModel pet={pet} />
          </PresentationControls>
          <Environment preset="city" />
        </Suspense>
        <mesh rotation={[-Math.PI / 2, 0, 0]} position={[0, -2.35, 0]} receiveShadow>
          <circleGeometry args={[4.2, 64]} />
          <shadowMaterial opacity={0.3} />
        </mesh>
      </Canvas>

      <div className="pet-viewer__overlay">
        <strong>{pet.label}</strong>
        <span>
          {locked ? '이미 서버에 등록된 반려동물입니다.' : '마우스 우클릭 드래그로 카탈로그를 넘겨보세요.'}
        </span>
      </div>
    </div>
  )
}
