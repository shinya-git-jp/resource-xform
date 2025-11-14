import type { Meta, StoryObj } from '@storybook/react';

import TransformDialog from './CodeTransformDialog';

const meta = {
  component: TransformDialog,
} satisfies Meta<typeof TransformDialog>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  args: {}
};