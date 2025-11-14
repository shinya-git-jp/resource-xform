import { TextField } from "@mui/material";
import CustomLabel from "../CustomLabel/CustomLabel";

interface CustomTextFieldProps {
    label?: string;
    useTooltip?: boolean;
    tooltipText?: string;
    value?: string;
    onChange?: (value: string) => void;
    error?: boolean;
    ariaLabel: string;
    placeholder?: string;
    dataTestId?: string;
    hideLabel?: boolean;
    multiline?: boolean;
    isRequired?: boolean;
}
const CustomTextField : React.FC<CustomTextFieldProps> = ({
    label = "",
    useTooltip = false,
    tooltipText = "Enter text",
    value = "",
    onChange = () => {},
    ariaLabel,
    placeholder = "",
    error = false,
    dataTestId = "",
    hideLabel = false,
    multiline = false,
    isRequired = true
}) => {
    return (
        <div>
            {!hideLabel &&
            <CustomLabel
                label={label}
                useTooltip={useTooltip}
                tooltipText={tooltipText}
            />
            }
            <TextField
                required ={isRequired}
                size="small"
                multiline={multiline}
                placeholder={placeholder}
                aria-label={ariaLabel}
                fullWidth={true}
                error={error}
                value={value}
                data-testid={dataTestId}
                onChange={(e) => onChange(e.target.value)}
            />
        </div>
    )
}

export default CustomTextField;