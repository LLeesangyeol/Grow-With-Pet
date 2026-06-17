export const PETS = [
  {
    id: 'minecraft_cat',
    label: 'Minecraft Cat',
    defaultName: '밀키',
    stats: { affection: 92, agility: 86, curiosity: 95 },
    serverPetType: 'cat',
    selectable: true,
    model: {
      basePath: '/models/cat/',
      obj: 'GatoBlanco.obj',
      mtl: 'GatoBlanco.mtl',
      scale: 0.28,
      position: [1.8, -1.15, 0],
      rotation: [0.05, -0.45, 0],
    },
    description: '호기심이 많고 빠르게 친해지는 고양이 타입 펫입니다.',
  },
  {
    id: 'pig',
    label: 'Minecraft Pig',
    defaultName: '핑코',
    stats: { affection: 84, agility: 58, curiosity: 71 },
    serverPetType: 'pig',
    selectable: true,
    model: {
      basePath: '/models/pig/',
      obj: 'untitled.obj',
      mtl: 'untitled.mtl',
      scale: 0.2,
      position: [1, -1.65, -0.55],
      rotation: [0, -0.35, 0],
    },
    description: '묵직하고 든든한 매력의 차분한 동반자입니다.',
  },
  {
    id: 'minecraft_dog',
    label: 'Minecraft Dog',
    defaultName: '코코',
    stats: { affection: 97, agility: 74, curiosity: 82 },
    serverPetType: 'dog',
    selectable: true,
    model: {
      basePath: '/models/minecraft_dog/',
      obj: 'zorronieve.obj',
      mtl: 'zorronieve.mtl',
      scale: 0.07,
      position: [0, -0.6, -0.95],
      rotation: [0, -0.4, 0],
    },
    description: '반응이 빠르고 주인에게 유독 충성스러운 마인크래프트 스타일 강아지입니다.',
  },
  {
    id: 'bird',
    label: 'Minecraft Bird',
    defaultName: '피오',
    stats: { affection: 78, agility: 96, curiosity: 88 },
    serverPetType: 'bird',
    selectable: true,
    model: {
      basePath: '/models/bird/',
      obj: 'untitled.obj',
      mtl: 'untitled.mtl',
      scale: 0.05,
      position: [0, -1.3, -0.95],
      rotation: [0, -0.2, 0],
    },
    description: '가볍고 영리해서 모험형 플레이와 잘 어울립니다.',
  },
]

export function getPetById(petId) {
  return PETS.find((pet) => pet.id === petId) ?? PETS[0]
}

export function getPetByServerType(serverPetType) {
  return PETS.find((pet) => pet.serverPetType === serverPetType) ?? PETS[0]
}

export function normalizePetStats(serverPet) {
  const matchedPet = getPetByServerType(serverPet.petType)
  return {
    ...matchedPet,
    defaultName: serverPet.petName,
    stats: {
      affection: serverPet.happiness ?? matchedPet.stats.affection,
      agility: serverPet.health ?? matchedPet.stats.agility,
      curiosity: 100 - Math.min(serverPet.hunger ?? 0, 100),
    },
    serverPet,
    description: `${matchedPet.description} 현재 레벨은 ${serverPet.level ?? 1} 입니다.`,
  }
}
