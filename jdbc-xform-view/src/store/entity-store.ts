import { create } from 'zustand'

export const useEntityStore = create<EntityStore>((set) => ({
  entities: [],
  entity: {
    id: "",
    savedName: "",
    name: "",
    phyName: "",
    databaseName: "",
    columns: [],
    uniqueKeys: [],
    foreignKeys: [],
    savedTime: new Date().toISOString()
  },
  resetEntity: () => set(() => ({
    entity: {
      id: "",
      savedName: "",
      name: "",
      phyName: "",
      databaseName: "",
      columns: [],
      uniqueKeys: [],
      foreignKeys: [],
      savedTime: new Date().toISOString()
    }
  })),
  setEntities: (entities) => set(() => ({ entities: entities })),
  setEntity: (entity) => set(() => ({entity : entity})),
  addEntity: (newEntity) => set((state) => ({ entities: [newEntity, ...state.entities] })),
  removeEntity: (id) => set((state) => ({ entities: state.entities.filter((entity) => entity.id !== id) })),
  editEntity: (id, newEntity) => set((state) => ({ entities: state.entities.map((entity) => (entity.id === id ? { ...entity, ...newEntity } : entity)) })),
  resetEntities: () => set(() => ({ entities: []})),
}))
