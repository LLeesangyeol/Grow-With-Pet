import { useEffect, useState } from 'react'
import { Float, Html } from '@react-three/drei'
import { MTLLoader } from 'three/examples/jsm/loaders/MTLLoader.js'
import { OBJLoader } from 'three/examples/jsm/loaders/OBJLoader.js'
import * as THREE from 'three'

export function PetModel({ pet }) {
  const [object, setObject] = useState(null)
  const [loadError, setLoadError] = useState('')

  useEffect(() => {
    let cancelled = false
    const mtlLoader = new MTLLoader()
    mtlLoader.setPath(pet.model.basePath)

    mtlLoader.load(
      pet.model.mtl,
      (materials) => {
        materials.preload()
        const objLoader = new OBJLoader()
        objLoader.setMaterials(materials)
        objLoader.setPath(pet.model.basePath)
        objLoader.load(
          pet.model.obj,
          (loadedObject) => {
            const box = new THREE.Box3().setFromObject(loadedObject)
            const center = box.getCenter(new THREE.Vector3())
            loadedObject.position.sub(center)

            loadedObject.traverse((child) => {
              if (!child.isMesh) return
              child.castShadow = true
              child.receiveShadow = true
              if (Array.isArray(child.material)) {
                child.material.forEach((material) => {
                  material.side = THREE.DoubleSide
                })
              } else if (child.material) {
                child.material.side = THREE.DoubleSide
              }
            })

            if (!cancelled) {
              setObject(loadedObject)
              setLoadError('')
            }
          },
          undefined,
          () => {
            if (!cancelled) {
              setLoadError('모델을 불러오지 못했습니다.')
            }
          },
        )
      },
      undefined,
      () => {
        if (!cancelled) {
          setLoadError('재질 파일을 불러오지 못했습니다.')
        }
      },
    )

    return () => {
      cancelled = true
    }
  }, [pet])

  if (loadError) {
    return (
      <Html center>
        <div className="model-fallback">{loadError}</div>
      </Html>
    )
  }

  if (!object) {
    return (
      <Html center>
        <div className="model-fallback">3D 펫을 불러오는 중...</div>
      </Html>
    )
  }

  return (
    <Float speed={2.2} rotationIntensity={0.16} floatIntensity={0.5}>
      <primitive
        object={object.clone()}
        scale={pet.model.scale}
        position={pet.model.position}
        rotation={pet.model.rotation}
      />
    </Float>
  )
}
