import type { Meta, StoryObj } from '@storybook/react';

import InputDialog from './CodeInputDialog';
import { useInputStore } from '../../../store/input-code-store';
import { within } from '@storybook/test';
import { CrudType } from '../../../types/enum';

const meta = {
  component: InputDialog,
  async beforeEach() {
    useInputStore.getState().resetScript();
  }
} satisfies Meta<typeof InputDialog>;

export default meta;

type Story = StoryObj<typeof meta>;

const args = {
  open: true,
  onSubmit: () => {},
  initialScript: {
    id: "",
    description: "",
    sqlScript: "",
    crudType: CrudType.SELECT,
    setting: null,
    entities: [],
    selectColumns: [],
    whereColumns: []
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

    await expect(saveNameField.value).toBe("");
    await expect(entityName.value).toBe("");
    await expect(phyName.value).toBe("");
    await expect(databaseName.value).toBe("");
    // await expect(columns).toBeVisible();
    // await expect(uniqueKey).not.toBeInTheDocument();
    // await expect(foreignKey).not.toBeInTheDocument();
  }
};