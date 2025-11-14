type EntityStore = {
  entities: Array<Entity>;
  entity: Entity;
  resetEntity: () => void;
  setEntities: (entities: Array<Entity>) => void;
  setEntity: (entity: Entity) => void;
  addEntity: (newEntity: Entity) => void;
  removeEntity: (id: string) => void;
  editEntity: (id: string, newEntity: Entity) => void;
  resetEntities: () => void;
};

type Entity = {
  id: string;
  savedName: string;
  name: string;
  phyName: string;
  databaseName: string;
  columns: Array<EntityColumn>;
  uniqueKeys: Array<EntityUniqueKey>;
  foreignKeys: Array<EntityForeignKey>;
  savedTime: string;
}
type EntityColumn = {
  id: number;
  columnName: string;
  phyName: string;
  dataType: string;
  isPrimaryKey: boolean;
  size: string;
  scale: string;
  exclusiveKey: boolean;
  generateType: string;
}
type EntityUniqueKey = {
  name: string;
  columns: Array<EntityUniqueKeyColumn>;
}
type EntityUniqueKeyColumn = {
  name: number;
}
type EntityForeignKey = {
  name: string;
  entity: string;
  columns: Array<EntityForeignKeyColumn>;
}
type EntityForeignKeyColumn = {
  srcColumn: string;
  refColumn: string;
  fixedValue: string;
}