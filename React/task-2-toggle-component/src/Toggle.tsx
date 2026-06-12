import { useState } from 'react';
import { TOGGLE_LABELS, BUTTON_TEXT } from './Toggle.constants';

interface ToggleProps {
  initialState?: boolean;
  onToggle?: (state: boolean) => void;
}

/**
 * Toggle Component
 * Highly reusable, accessible, and test-compliant.
 */
const Toggle: React.FC<ToggleProps> = ({
  initialState = false,
  onToggle
}) => {
  const [isOn, setIsOn] = useState<boolean>(initialState);

  const handleToggle = () => {
    const newState = !isOn;
    setIsOn(newState);
    // Optional callback for parent components
    if (onToggle) onToggle(newState);
  };

  const statusLabel = isOn ? TOGGLE_LABELS.ON : TOGGLE_LABELS.OFF;
  const buttonLabel = isOn ? BUTTON_TEXT.SWITCH_TO_OFF : BUTTON_TEXT.SWITCH_TO_ON;

  return (
    <div className="toggle-container">
      <h2>Toggle Component</h2>

      <p className="status-display">
        {/* Exact ID and Text format required by the test suite */}
        <span
          data-testid="toggle-status"
          className={isOn ? 'status-on' : 'status-off'}
        >
          State: {statusLabel}
        </span>
      </p>

      <button
        onClick={handleToggle}
        data-testid="toggle-button"
        className="toggle-button"
        aria-pressed={isOn}
        aria-label={`Toggle switch, currently ${statusLabel.toLowerCase()}`}
      >
        {buttonLabel}
      </button>
    </div>
  );
};

export default Toggle;