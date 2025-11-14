import type { Meta, StoryObj } from '@storybook/react';

import EntityListPage from './EntityListPage';
import { useEntityStore } from '../../../store/entity-store';
import { expect, screen, userEvent, waitFor, within } from '@storybook/test';

const meta = {
  component: EntityListPage,
  async beforeEach() {
    useEntityStore.getState().resetEntities();
  }
} satisfies Meta<typeof EntityListPage>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {},
  name: '初期状態の場合、全てのコンポネントの状態が正しいこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    await expect(canvas.getByTestId("empty-entity-image")).toBeVisible();
  }
};


export const NewButtonOnClicked: Story = {
  args: {},
  name: '「新規作成」ボタンを押下すると、設定作成ダイヤログが表示されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await newButton.click();
    const dialog = screen.getByRole("dialog");
    await expect(dialog).toBeVisible();
  }
}; 

export const EntityDialogOnClose: Story = {
  args: {},
  name: 'エンティティ作成ダイヤログにクロスボタンを押下すると、ダイヤログが閉じれること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await newButton.click();
    const dialog = screen.getByRole("dialog");
    const closeButton = within(dialog).getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
  }
};

export const EntityDialogNewItem: Story = {
  args: {},
  name: 'エンティティ作成ダイヤログに正しい情報が入力されると、新しいアイテムが追加されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await userEvent.click(newButton);
    const dialog = screen.getByRole("dialog");
    await waitFor(async () => {
      await expect(dialog).toBeVisible();
    });
    
    const saveNameField = screen.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = screen.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = screen.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = screen.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = screen.getByText("新しいカラムを追加する") as HTMLButtonElement;

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(addColumnButton);

    await waitFor(async () => {
      await expect((await screen.findByText("エンティティカラム詳細"))).toBeVisible();
    });   
    const columnName = screen.getByPlaceholderText("カラム名") as HTMLInputElement;
    const columnPhyName = (await screen.findAllByPlaceholderText("物理名"))[1] as HTMLInputElement;
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0];
    const columnSize = screen.getByPlaceholderText("サイズ") as HTMLInputElement;
    const columnScale = screen.getByPlaceholderText("スケール") as HTMLInputElement;
    const columnGenerateType = (screen.getByLabelText("generateType") as HTMLDivElement).children[0];
    const columnExclusiveFlag = screen.getByLabelText("排他フラグ") as HTMLInputElement;
    const columnIsPrimaryKey = screen.getByLabelText("プライマリキー") as HTMLInputElement;
    const addColumnSaveButton = screen.getByText("追加") as HTMLButtonElement;


    await userEvent.type(columnName, "TestColumn");
    await userEvent.type(columnPhyName, "TestColumnPhyName");
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "3");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);

    await expect(screen.getByText("TestColumn")).toBeVisible();
    await expect(screen.getByText("TestColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
    await expect((await screen.findAllByText("true")).length).toBe(2);

    await userEvent.click(screen.getByText("保存"));

    const closeButton = within(dialog).getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
    await expect(screen.getByText("TestSaveName")).toBeVisible();
  }
};


export const EntityDialogNewFalseItem: Story = {
  args: {},
  name: 'エンティティ作成ダイヤログに不正解情報が入力されると、新しいアイテムが追加されないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await userEvent.click(newButton);
    const dialog = screen.getByRole("dialog");
    await waitFor(async () => {
      await expect(dialog).toBeVisible();
    });
    
    const entityName = screen.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = screen.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = screen.getByPlaceholderText("データベース名") as HTMLInputElement;

    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(screen.getByText("保存"));

    const closeButton = within(dialog).getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
    await expect(screen.queryByText("TestSaveName")).toBe(null);
  }
};


export const CheckedEntityItem: Story = {
  args: {},
  name: 'エンティティアイテムにチェックボックスをチェックすると、削除ボタンとエクスポートボタンがアクティブになること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await userEvent.click(newButton);
    const dialog = screen.getByRole("dialog");
    await waitFor(async () => {
      await expect(dialog).toBeVisible();
    });
    
    const saveNameField = screen.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = screen.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = screen.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = screen.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = screen.getByText("新しいカラムを追加する") as HTMLButtonElement;

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(addColumnButton);

    await waitFor(async () => {
      await expect((await screen.findByText("エンティティカラム詳細"))).toBeVisible();
    });   
    const columnName = screen.getByPlaceholderText("カラム名") as HTMLInputElement;
    const columnPhyName = (await screen.findAllByPlaceholderText("物理名"))[1] as HTMLInputElement;
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0];
    const columnSize = screen.getByPlaceholderText("サイズ") as HTMLInputElement;
    const columnScale = screen.getByPlaceholderText("スケール") as HTMLInputElement;
    const columnGenerateType = (screen.getByLabelText("generateType") as HTMLDivElement).children[0];
    const columnExclusiveFlag = screen.getByLabelText("排他フラグ") as HTMLInputElement;
    const columnIsPrimaryKey = screen.getByLabelText("プライマリキー") as HTMLInputElement;
    const addColumnSaveButton = screen.getByText("追加") as HTMLButtonElement;


    await userEvent.type(columnName, "TestColumn");
    await userEvent.type(columnPhyName, "TestColumnPhyName");
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "3");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);

    await expect(screen.getByText("TestColumn")).toBeVisible();
    await expect(screen.getByText("TestColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
    await expect((await screen.findAllByText("true")).length).toBe(2);

    await userEvent.click(screen.getByText("保存"));

    const closeButton = within(dialog).getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
    await expect(screen.getByText("TestSaveName")).toBeVisible();
    const checkbox = screen.getByTestId("entity-checkbox-0"); 
    await userEvent.click(checkbox.children[0]);
    const deleteButton = screen.getByRole("button", { name: "削除" });
    const exportButton = screen.getByRole("button", { name: "エクスポート" });
    await expect(deleteButton).toBeEnabled();
    await expect(exportButton).toBeEnabled();
  }
};


export const UncheckedEntityItem: Story = {
  args: {},
  name: 'エンティティアイテムにチェックボックスをチェックすると、削除ボタンとエクスポートボタンがアクティブになること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await userEvent.click(newButton);
    const dialog = screen.getByRole("dialog");
    await waitFor(async () => {
      await expect(dialog).toBeVisible();
    });
    
    const saveNameField = screen.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = screen.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = screen.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = screen.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = screen.getByText("新しいカラムを追加する") as HTMLButtonElement;

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(addColumnButton);

    await waitFor(async () => {
      await expect((await screen.findByText("エンティティカラム詳細"))).toBeVisible();
    });   
    const columnName = screen.getByPlaceholderText("カラム名") as HTMLInputElement;
    const columnPhyName = (await screen.findAllByPlaceholderText("物理名"))[1] as HTMLInputElement;
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0];
    const columnSize = screen.getByPlaceholderText("サイズ") as HTMLInputElement;
    const columnScale = screen.getByPlaceholderText("スケール") as HTMLInputElement;
    const columnGenerateType = (screen.getByLabelText("generateType") as HTMLDivElement).children[0];
    const columnExclusiveFlag = screen.getByLabelText("排他フラグ") as HTMLInputElement;
    const columnIsPrimaryKey = screen.getByLabelText("プライマリキー") as HTMLInputElement;
    const addColumnSaveButton = screen.getByText("追加") as HTMLButtonElement;


    await userEvent.type(columnName, "TestColumn");
    await userEvent.type(columnPhyName, "TestColumnPhyName");
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "3");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);

    await expect(screen.getByText("TestColumn")).toBeVisible();
    await expect(screen.getByText("TestColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
    await expect((await screen.findAllByText("true")).length).toBe(2);

    await userEvent.click(screen.getByText("保存"));

    const closeButton = within(dialog).getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
    await expect(screen.getByText("TestSaveName")).toBeVisible();
    const checkbox = screen.getByTestId("entity-checkbox-0"); 
    await userEvent.click(checkbox.children[0]);
    const deleteButton = screen.getByRole("button", { name: "削除" });
    const exportButton = screen.getByRole("button", { name: "エクスポート" });
    await expect(deleteButton).toBeEnabled();
    await expect(exportButton).toBeEnabled();
    await userEvent.click(checkbox.children[0]);
    await expect(deleteButton).toBeDisabled();
    await expect(exportButton).toBeDisabled();
  }
};

export const ShowEntityDetails: Story = {
  args: {},
  name: 'エンティティアイテムを押下すると、ダイヤログが表示され、正しい情報が表示されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const newButton = canvas.getByRole("button", { name: "新規作成" });
    await userEvent.click(newButton);
    const dialog = screen.getByRole("dialog");
    await waitFor(async () => {
      await expect(dialog).toBeVisible();
    });
    
    const saveNameField = screen.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = screen.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = screen.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = screen.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = screen.getByText("新しいカラムを追加する") as HTMLButtonElement;

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(addColumnButton);

    await waitFor(async () => {
      await expect((await screen.findByText("エンティティカラム詳細"))).toBeVisible();
    });   
    const columnName = screen.getByPlaceholderText("カラム名") as HTMLInputElement;
    const columnPhyName = (await screen.findAllByPlaceholderText("物理名"))[1] as HTMLInputElement;
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0];
    const columnSize = screen.getByPlaceholderText("サイズ") as HTMLInputElement;
    const columnScale = screen.getByPlaceholderText("スケール") as HTMLInputElement;
    const columnGenerateType = (screen.getByLabelText("generateType") as HTMLDivElement).children[0];
    const columnExclusiveFlag = screen.getByLabelText("排他フラグ") as HTMLInputElement;
    const columnIsPrimaryKey = screen.getByLabelText("プライマリキー") as HTMLInputElement;
    const addColumnSaveButton = screen.getByText("追加") as HTMLButtonElement;


    await userEvent.type(columnName, "TestColumn");
    await userEvent.type(columnPhyName, "TestColumnPhyName");
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "3");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);

    await expect(screen.getByText("TestColumn")).toBeVisible();
    await expect(screen.getByText("TestColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
    await expect((await screen.findAllByText("true")).length).toBe(2);

    await userEvent.click(screen.getByText("保存"));

    const closeButton = screen.getByRole("button", { name: "close" });
    await userEvent.click(closeButton);
    await waitFor(() => {
      expect(dialog).not.toBeVisible();
    });
    await expect(screen.getByText("TestSaveName")).toBeVisible();
    await userEvent.click(screen.getByTestId("entity-item-0"));

    await expect(screen.getByRole("dialog")).toBeVisible();
    await expect(saveNameField).toBeVisible();
    await expect(entityName.value).toBe("TestEntity");
    await expect(phyName.value).toBe("TestPhyName");
    await expect(databaseName.value).toBe("TestDatabaseName");
    await expect(screen.getByText("TestColumn")).toBeVisible();
    await expect(screen.getByText("TestColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
  }
};