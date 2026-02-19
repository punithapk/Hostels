export interface ITenant {
  id?: string;
  hostelName?: string;
  ownerName?: string;
  contactEmail?: string;
  contactPhone?: string | null;
  address?: string | null;
  subscriptionPlan?: string | null;
  active?: boolean;
}

export const defaultValue: Readonly<ITenant> = {
  active: false,
};
