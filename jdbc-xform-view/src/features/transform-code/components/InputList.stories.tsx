import type { Meta, StoryObj } from '@storybook/react';

import InputList from './CodeInputListPage';

const meta = {
  component: InputList,
} satisfies Meta<typeof InputList>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {}
};