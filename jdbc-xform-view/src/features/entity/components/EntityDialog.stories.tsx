import type { Meta, StoryObj } from '@storybook/react';

import { expect, screen, userEvent, waitFor, within } from '@storybook/test';
import { useEntityStore } from '../../../store/entity-store';
import EntityDialog from './EntityDialog';

const meta = {
  component: EntityDialog,
  async beforeEach() {
    useEntityStore.getState().resetEntity();
  }
} satisfies Meta<typeof EntityDialog>;

export default meta;

type Story = StoryObj<typeof meta>;

const args = {
  open: true,
  onSubmit: () => {},
  initialEntity: {
    id: "",
    savedName: "",
    name: "",
    phyName: "",
    databaseName: "",
    columns: [],
    uniqueKeys: [],
    foreignKeys: [],
    savedTime: "",
  },
  onClose: () => {},
}

export const Default: Story = {
  args: args,
  name: '初期状態の場合、全てのフィールドが空になりこと。',
  play: async ({canvasElement}) => {
    
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("");
    await expect(databaseName.value).toBe("");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
  }
};

export const RequiredSaveName: Story = {
  args: args,
  name: '保存名フィールドが空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.click(canvas.getByText("保存"));
    

    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("TestEntity");
    await expect(phyName.value).toBe("TestPhyName");
    await expect(databaseName.value).toBe("TestDatabaseName");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    expect(saveNameField.checkValidity()).toBe(false);
    expect(saveNameField.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};

export const RequiredEntityName: Story = {
  args: args,
  name: 'エンティティ名フィールドが空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.click(canvas.getByText("保存"));
    

    await expect(saveNameField.value).toBe("TestSaveName");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("TestPhyName");
    await expect(databaseName.value).toBe("TestDatabaseName");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    expect(entityName.checkValidity()).toBe(false);
    expect(entityName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};

export const RequiredDatabaseName: Story = {
  args: args,
  name: 'データベース名フィールドが空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(canvas.getByText("保存"));
    
    await expect(saveNameField.value).toBe("TestSaveName");
    await expect(entityName.value).toBe("TestEntity");
    await expect(phyName.value).toBe("TestPhyName");
    await expect(databaseName.value).toBe("");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    expect(databaseName.checkValidity()).toBe(false);
    expect(databaseName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};


export const RequiredPhyName: Story = {
  args: args,
  name: '物理名が空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.click(canvas.getByText("保存"));
    
    await expect(saveNameField.value).toBe("TestSaveName");
    await expect(entityName.value).toBe("TestEntity");
    await expect(databaseName.value).toBe("TestDatabaseName");
    await expect(phyName.value).toBe("");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    expect(phyName.checkValidity()).toBe(false);
    expect(phyName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};


export const RequiredColumns: Story = {
  args: args,
  name: 'カラムが空の場合、保存ボタンをを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    let alertMessage = null;
    const originalAlert = window.alert;
    window.alert = (msg) => {
      alertMessage = msg;
    };
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const columns = canvas.getByText("No rows");
    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(canvas.getByText("保存"));
    
    await expect(saveNameField.value).toBe("TestSaveName");
    await expect(entityName.value).toBe("TestEntity");
    await expect(databaseName.value).toBe("TestDatabaseName");
    await expect(phyName.value).toBe("TestPhyName");
    await expect(columns).toBeVisible();
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    await waitFor(() => {
      expect(alertMessage).toBe('カラムを追加してください。');
    });

    window.alert = originalAlert;
  }
};

export const RequiredUniqueKeys: Story = {
  args: args,
  name: 'ユーニックキーが空の場合、保存ボタンを押下すると、保存が成功し、全てのフィールドが空になること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    let alertMessage = null;
    const originalAlert = window.alert;
    window.alert = (msg) => {
      alertMessage = msg;
    };

    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

    const uniqueKey = canvas.queryByText("ユニークキー - 1")
    const foreignKey = canvas.queryByText("外部キー - 1");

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

    await userEvent.click(canvas.getByText("保存"));

    
    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("");
    await expect(databaseName.value).toBe("");
    await expect(uniqueKey).not.toBeInTheDocument();
    await expect(foreignKey).not.toBeInTheDocument();
    await expect(screen.getByText("No rows")).toBeVisible();

    
    await waitFor(() => {
      expect(alertMessage).toBe('保存しました。');
    });

    window.alert = originalAlert;
  }
};


export const ColumnDialogIsShown: Story = {
  args: args,
  name: '「新しいカラムを追加する」ボタンを押下すると、「エンティティカラム詳細」ダイヤログが表示される。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;
    await userEvent.type(saveNameField, "TestSaveName");
    await userEvent.type(entityName, "TestEntity");
    await userEvent.type(databaseName, "TestDatabaseName");
    await userEvent.type(phyName, "TestPhyName");
    await userEvent.click(addColumnButton);

    await expect(await screen.findByText("エンティティカラム詳細")).toBeVisible();
  }
};

export const RequiredColumnName: Story = {
  args: args,
  name: '「エンティティカラム詳細」のカラム名が空の場合、追加出来ないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.type(columnPhyName, "TestColumnPhyName");
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "0");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);
    
    expect(columnName.checkValidity()).toBe(false);
    expect(columnName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};


export const RequiredColumnPhyName: Story = {
  args: args,
  name: '「エンティティカラム詳細」の物理名が空の場合、追加出来ないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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
    await userEvent.dblClick(columnDataType);
    await userEvent.click(
      screen.getByRole('option', { name: 'VARCHAR' })
    );

    await userEvent.type(columnSize, "255");
    await userEvent.type(columnScale, "0");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);
    
    expect(columnPhyName.checkValidity()).toBe(false);
    expect(columnPhyName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};


export const RequiredColumnSize: Story = {
  args: args,
  name: '「エンティティカラム詳細」のサイズが空の場合、追加出来ないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0] as HTMLInputElement;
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
    await userEvent.type(columnScale, "0");
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);
    
    expect(columnSize.checkValidity()).toBe(false);
    expect(columnSize.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};

export const RequiredColumnScale: Story = {
  args: args,
  name: '「エンティティカラム詳細」のスケールが空の場合、追加出来ないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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
    const columnDataType = (screen.getByTestId("dataTypeSelect") as HTMLDivElement).children[0] as HTMLInputElement;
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
    await userEvent.click(columnGenerateType);
    await userEvent.click(
      screen.getByRole('option', { name: 'RANDOM ID' })
    );
    await userEvent.click(columnExclusiveFlag);
    await userEvent.click(columnIsPrimaryKey);
    await userEvent.click(addColumnSaveButton);
    
    expect(columnScale.checkValidity()).toBe(false);
    expect(columnScale.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};


export const EditColumnDialog: Story = {
  args: args,
  name: 'エンティティカラムの「編集」ボタンを押下すると、「エンティティカラム詳細」が表示され、フィールドが正しく表示されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    const columnEditButton = screen.getByText("編集") as HTMLButtonElement;
    await userEvent.click(columnEditButton);
    await expect(await screen.findByText("エンティティカラム詳細")).toBeVisible();
    await expect(columnName.value).toBe("TestColumn");
    await expect(columnPhyName.value).toBe("TestColumnPhyName");
    await expect(columnDataType.textContent).toBe("VARCHAR");
    await expect(columnSize.value).toBe("255");
    await expect(columnScale.value).toBe("3");
    await expect(columnGenerateType.textContent).toBe("RANDOM ID");
    await expect(columnExclusiveFlag.checked).toBe(true);
    await expect(columnIsPrimaryKey.checked).toBe(true);
  }
};

export const UpdateColumnDialog: Story = {
  args: args,
  name: 'エンティティカラムの「編集」ボタンを押下すると、「エンティティカラム詳細」の「追加」ボタンを押下したら、カラムが正しく更新されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    const columnEditButton = screen.getByText("編集") as HTMLButtonElement;
    await userEvent.click(columnEditButton);
    await expect(await screen.findByText("エンティティカラム詳細")).toBeVisible();
    await expect(columnName.value).toBe("TestColumn");
    await expect(columnPhyName.value).toBe("TestColumnPhyName");
    await expect(columnDataType.textContent).toBe("VARCHAR");
    await expect(columnSize.value).toBe("255");
    await expect(columnScale.value).toBe("3");
    await expect(columnGenerateType.textContent).toBe("RANDOM ID");
    await expect(columnExclusiveFlag.checked).toBe(true);
    await expect(columnIsPrimaryKey.checked).toBe(true);

    await userEvent.clear(columnName);
    await userEvent.type(columnName, "UpdatedColumn");
    await userEvent.clear(columnPhyName);
    await userEvent.type(columnPhyName, "UpdatedColumnPhyName");
    await userEvent.click(addColumnSaveButton);
    
    await expect(screen.getByText("UpdatedColumn")).toBeVisible();
    await expect(screen.getByText("UpdatedColumnPhyName")).toBeVisible();
    await expect(screen.getByText("VARCHAR")).toBeVisible();
    await expect(screen.getByText("255")).toBeVisible();
    await expect(screen.getByText("3", {exact: true})).toBeVisible();
    await expect(screen.getByText("RandomID")).toBeVisible();
    await expect((await screen.findAllByText("true")).length).toBe(2);
  }
};

export const DeleteColumnDialog: Story = {
  args: args,
  name: 'エンティティカラムの「削除」ボタンを押下すると、削除されたカラムが正しく削除されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    const columnDeleteButton = screen.getByText("削除") as HTMLButtonElement;
    await userEvent.click(columnDeleteButton);

    await expect(screen.getByText("No rows")).toBeVisible();
  }
};

export const AddNewUniqueKey: Story = {
  args: args,
  name: '「新しいユーニックキーを追加する」ボタンを押下すると、新しいユニークキーコンポネントが追加され、タイトルの順番が正しく表示されること。',
  play: async () => {
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await expect(await screen.findByText("ユニークキー - 1")).toBeVisible();
    await expect(await screen.findByText("ユニークキー - 2")).toBeVisible();

    await expect(screen.getByText("No rows")).toBeVisible();
  }
};


export const DeleteUniqueKey: Story = {
  args: args,
  name: 'ユーニックキーコンポネントに「削除」ボタンを押下すると、コンポネントが削除されること。',
  play: async () => {
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await expect(await screen.findByText("ユニークキー - 1")).toBeVisible();
    await expect(await screen.findByText("ユニークキー - 2")).toBeVisible();
    await userEvent.click(screen.getByTestId("delete-unique-key-1"));
    await userEvent.click(screen.getByTestId("delete-unique-key-1"));
    await expect(await screen.queryByText("ユニークキー - 1")).toBe(null);
    await expect(await screen.queryByText("ユニークキー - 2")).toBe(null);

    await expect(screen.getByText("No rows")).toBeVisible();
  }
};

export const AddNewUniqueKeyColumn: Story = {
  args: args,
  name: '外部キーコンポネントに「新しい外部キーカラムを追加する」ボタンを押下すると、新しい外部キーカラムコンポネントが追加されること。',
  play: async () => {
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await expect(await screen.findByText("ユニークキー - 1")).toBeVisible();
    await expect(await screen.findByText("ユニークキー - 2")).toBeVisible();
    await userEvent.click(screen.getByTestId("add-unique-key-column-1"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-1"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await expect(screen.getByTestId("unique-key-column-select-1-1")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-1-2")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-1")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-2")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-3")).toBeVisible();

    await expect(screen.getByText("No rows")).toBeVisible();
  }
};


export const DeleteUniqueKeyColumn: Story = {
  args: args,
  name: 'ユーニックキーカラムコンポネントに「削除」ボタンを押下すると、コンポネントが削除されること。',
  play: async () => {
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await expect(await screen.findByText("ユニークキー - 1")).toBeVisible();
    await expect(await screen.findByText("ユニークキー - 2")).toBeVisible();
    await userEvent.click(screen.getByTestId("add-unique-key-column-1"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-1"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-2"));
    await expect(screen.getByTestId("unique-key-column-select-1-1")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-1-2")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-1")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-2")).toBeVisible();
    await expect(screen.getByTestId("unique-key-column-select-2-3")).toBeVisible();
    await userEvent.click(screen.getByTestId("delete-unique-key-column-1-1"));
    await userEvent.click(screen.getByTestId("delete-unique-key-column-1-1"));
    await expect(screen.queryByTestId("unique-key-column-select-1-1")).toBe(null);
    await userEvent.click(screen.getByTestId("delete-unique-key-column-2-1"));
    await userEvent.click(screen.getByTestId("delete-unique-key-column-2-1"));
    await userEvent.click(screen.getByTestId("delete-unique-key-column-2-1"));
    await expect(screen.queryByTestId("unique-key-column-select-2-1")).toBe(null);
    

    await expect(screen.getByText("No rows")).toBeVisible();
  }
};

export const UniqueKeyColumnSelect: Story = {
  args: args,
  name: 'ユーニックキーカラムコンポネントのカラムを押下すると、「カラム」にあるアイテムが表示されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);

    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    
    await userEvent.click(addColumnButton);
    
    await userEvent.type(columnName, "TestColumn2");
    await userEvent.type(columnPhyName, "TestColumnPhyName2");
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

    await userEvent.click(screen.getByText("新しいユニークキーを追加する"));
    await userEvent.click(screen.getByTestId("add-unique-key-column-1"));
    await userEvent.click(screen.getByTestId("unique-key-column-select-1-1").children[0]);
    await waitFor(() => {
      expect(screen.getByTestId("unique-key-column-select-item-1")).toBeVisible();
      expect(screen.getByTestId("unique-key-column-select-item-2")).toBeVisible();
    });
  }
};


export const AddNewForeignKey: Story = {
  args: args,
  name: '「新しい外部キーを追加する」ボタンを押下すると、新しい外部キーコンポネントが追加され、タイトルの順番が正しく表示されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));

    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    await expect(await canvas.findByText("外部キー - 2")).toBeVisible();
  }
};

export const DeleteForeignKey: Story = {
  args: args,
  name: '外部キーコンポネントに「削除」ボタンを押下すると、コンポネントが削除されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));

    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    await expect(await canvas.findByText("外部キー - 2")).toBeVisible();

    await userEvent.click(canvas.getByTestId("delete-foreign-key-1"));
    await userEvent.click(canvas.getByTestId("delete-foreign-key-1"));
    await expect(screen.queryByText("ユニークキー - 1")).toBe(null);
    await expect(screen.queryByText("ユニークキー - 2")).toBe(null);
  }
};

export const AddNewForeignKeyDetails: Story = {
  args: args,
  name: '外部キーコンポネントに「新しい外部キーカラムを追加する」ボタンを押下すると、新しい外部キーカラムコンポネントが追加されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));

    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    await expect(await canvas.findByText("外部キー - 2")).toBeVisible();

    await userEvent.click(canvas.getByTestId("add-foreign-key-column-1"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-1"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));

    await expect(screen.getByTestId("foreign-key-column-select-1-1")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-1-2")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-1")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-2")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-3")).toBeVisible();
  }
};

export const DeleteForeignKeyColumns: Story = {
  args: args,
  name: '外部キーカラムコンポネントに「削除」ボタンを押下すると、コンポネントが削除されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));

    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    await expect(await canvas.findByText("外部キー - 2")).toBeVisible();

    await userEvent.click(canvas.getByTestId("add-foreign-key-column-1"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-1"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));
    await userEvent.click(canvas.getByTestId("add-foreign-key-column-2"));

    await expect(screen.getByTestId("foreign-key-column-select-1-1")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-1-2")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-1")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-2")).toBeVisible();
    await expect(screen.getByTestId("foreign-key-column-select-2-3")).toBeVisible();

    await userEvent.click(screen.getByTestId("delete-foreign-key-column-1-1"));
    await userEvent.click(screen.getByTestId("delete-foreign-key-column-1-1"));
    await expect(screen.queryByTestId("foreign-key-column-select-1-1")).toBe(null);
    await userEvent.click(screen.getByTestId("delete-foreign-key-column-2-1"));
    await userEvent.click(screen.getByTestId("delete-foreign-key-column-2-1"));
    await userEvent.click(screen.getByTestId("delete-foreign-key-column-2-1"));
    await expect(screen.queryByTestId("foreign-key-column-select-2-1")).toBe(null);
  }
};

export const ForeignKeyColumns: Story = {
  args: args,
  name: '外部キーカラムコンポネントに「削除」ボタンを押下すると、コンポネントが削除されること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    
    await userEvent.click(addColumnButton);
    
    await userEvent.type(columnName, "TestColumn2");
    await userEvent.type(columnPhyName, "TestColumnPhyName2");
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

    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));

    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();

    await userEvent.click(canvas.getByTestId("add-foreign-key-column-1"));
    await userEvent.click(canvas.getByTestId("foreign-key-column-select-1-1").children[0]);
    await waitFor(() => {
      expect(screen.getByTestId("foreign-key-column-select-item-1")).toBeVisible();
      expect(screen.getByTestId("foreign-key-column-select-item-1")).toHaveTextContent("TestColumn");
      expect(screen.getByTestId("foreign-key-column-select-item-2")).toBeVisible();
      expect(screen.getByTestId("foreign-key-column-select-item-2")).toHaveTextContent("TestColumn2");
    });
  }
};



export const RequiredUniqueKeyName: Story = {
  args: args,
  name: 'ユーニックキー名が空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しいユニークキーを追加する"));
    await expect(await canvas.findByText("ユニークキー - 1")).toBeVisible();

    await userEvent.click(canvas.getByText("保存"));
    
    const uniqueKeyName = screen.getByPlaceholderText("ユニークキー名") as HTMLInputElement;
    expect(uniqueKeyName.value).toBe(''); 
    expect(uniqueKeyName.checkValidity()).toBe(false);
    expect(uniqueKeyName.validationMessage).toBe('このフィールドを入力してください。'); 
  }
};



export const RequiredUniqueKeyColumns: Story = {
  args: args,
  name: 'ユーニックキー名が空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    let alertMessage = null;
    const originalAlert = window.alert;
    window.alert = (msg) => {
      alertMessage = msg;
    };

    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しいユニークキーを追加する"));
    await expect(await canvas.findByText("ユニークキー - 1")).toBeVisible();

    
    const uniqueKeyName = screen.getByPlaceholderText("ユニークキー名") as HTMLInputElement;
    await userEvent.type(uniqueKeyName, 'uk1');

    await userEvent.click(canvas.getByText("保存"));
    await waitFor(() => {
      expect(alertMessage).toBe("ユニークキーのカラムを入力してください。");
    });
    window.alert = originalAlert;
  }
};


export const RequiredForeignKeyName: Story = {
  args: args,
  name: '外部キー名が空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    const foreignKeyName = screen.getByPlaceholderText("外部キー名") as HTMLInputElement;
    
    await userEvent.click(canvas.getByText("保存"));
    expect(foreignKeyName.value).toBe(''); 
    expect(foreignKeyName.checkValidity()).toBe(false);
    expect(foreignKeyName.validationMessage).toBe('このフィールドを入力してください。'); 
    
  }
};

export const RequiredForeignKeyRefEntity: Story = {
  args: args,
  name: '外部キーの参照エンティティが空の場合、保存ボタンを押下すると、保存できないこと。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    const foreignKeyName = screen.getByPlaceholderText("外部キー名") as HTMLInputElement;
    await userEvent.type(foreignKeyName, 'fk1');
    const foreignKeyRefName = screen.getByPlaceholderText("参照エンティティ") as HTMLInputElement;
    await userEvent.click(canvas.getByText("保存"));
    expect(foreignKeyRefName.value).toBe(''); 
    expect(foreignKeyRefName.checkValidity()).toBe(false);
    expect(foreignKeyRefName.validationMessage).toBe('このフィールドを入力してください。'); 
    
  }
};

export const RequiredForeignKeySourceColumn: Story = {
  args: args,
  name: '外部キーの元カラムが空の場合、保存ボタンを押下すると、保存できること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    let alertMessage = null;
    const originalAlert = window.alert;
    window.alert = (msg) => {
      alertMessage = msg;
    };
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    const foreignKeyName = screen.getByPlaceholderText("外部キー名") as HTMLInputElement;
    await userEvent.type(foreignKeyName, 'fk1');
    const foreignKeyRefName = screen.getByPlaceholderText("参照エンティティ") as HTMLInputElement;
    await userEvent.type(foreignKeyRefName, 'refEntity1');
    await userEvent.click(canvas.getByText("新しい詳細を追加する"));
    const foreignKeyColumnSelect = screen.getByTestId("foreign-key-column-select-1-1");
    const foreignKeyColumnFixedValue = screen.getByPlaceholderText("固定値") as HTMLInputElement;
    await userEvent.click(foreignKeyColumnSelect.children[0]);
    await userEvent.click(screen.getByRole('option', { name: 'TestColumn' }));
    await userEvent.type(foreignKeyColumnFixedValue, 'fixedValue1');
    await userEvent.click(canvas.getByText("保存"));
    
    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("");
    await expect(databaseName.value).toBe("");
    await expect(screen.getByText("No rows")).toBeVisible();

    
    await waitFor(() => {
      expect(alertMessage).toBe('保存しました。');
    });

    window.alert = originalAlert;
  }
};


export const RequiredForeignKeyFixedValue: Story = {
  args: args,
  name: '外部キーの参照カラムと固定値が空の場合、保存ボタンを押下すると、保存できること。',
  play: async ({canvasElement}) => {
    const canvas = within(canvasElement);
    
    let alertMessage = null;
    const originalAlert = window.alert;
    window.alert = (msg) => {
      alertMessage = msg;
    };
    
    const saveNameField = canvas.getByPlaceholderText("保存名") as HTMLInputElement;
    const entityName = canvas.getByPlaceholderText("エンティティ名") as HTMLInputElement;
    const phyName = canvas.getByPlaceholderText("物理名") as HTMLInputElement;
    const databaseName = canvas.getByPlaceholderText("データベース名") as HTMLInputElement;
    const addColumnButton = canvas.getByText("新しいカラムを追加する") as HTMLButtonElement;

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

    await userEvent.click(canvas.getByText("新しい外部キーを追加する"));
    await expect(await canvas.findByText("外部キー - 1")).toBeVisible();
    const foreignKeyName = screen.getByPlaceholderText("外部キー名") as HTMLInputElement;
    await userEvent.type(foreignKeyName, 'fk1');
    const foreignKeyRefName = screen.getByPlaceholderText("参照エンティティ") as HTMLInputElement;
    await userEvent.type(foreignKeyRefName, 'refEntity1');
    await userEvent.click(canvas.getByText("新しい詳細を追加する"));
    const foreignKeyColumnSelect = screen.getByTestId("foreign-key-column-select-1-1");
    const foreignKeyColumnRefColumn = screen.getByPlaceholderText("参照カラム") as HTMLInputElement;
    await userEvent.click(foreignKeyColumnSelect.children[0]);
    await userEvent.click(screen.getByRole('option', { name: 'TestColumn' }));
    await userEvent.type(foreignKeyColumnRefColumn, 'refColumn1');
    await userEvent.click(canvas.getByText("保存"));
    
    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("");
    await expect(databaseName.value).toBe("");
    await expect(screen.getByText("No rows")).toBeVisible();

    
    await waitFor(() => {
      expect(alertMessage).toBe('保存しました。');
    });

    window.alert = originalAlert;
  }
};


// export const ImportEntity: Story = {
//   args: args,
//   name: 'インポートボタンを押下すると、ファイルダイヤログが表示され、選択されたファイルのフォーマットが正しいの場合、フィールドが正しくインポートされること。',
//   play: async ({canvasElement}) => {
//     let canvas = within(canvasElement);
    
//     const importButton = canvas.getByText("インポート") as HTMLButtonElement;
//     let wasClicked = false;
//     importButton.click = () => { wasClicked = true; };
//     await userEvent.click(importButton);
//     await expect(wasClicked).toBe(true);
//     const fileInput = screen.getByTestId("fileInputEntityDialog");

//     await userEvent.upload(fileInput, new File(['{"name":"TestEntity","columns":[{"name":"TestColumn","type":"VARCHAR","size":255,"scale":3,"generateType":"RANDOM ID","exclusiveFlag":true,"isPrimaryKey":true}],"uniqueKeys":[],"foreignKeys":[]}'], 'entity.json', { type: 'application/json' }));
    
//   }
// };