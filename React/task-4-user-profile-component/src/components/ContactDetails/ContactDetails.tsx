import type { ContactDetails as ContactDetailsType } from '../../types/user'

interface ContactDetailsProps {
  email: string
  contact: ContactDetailsType
}

export function ContactDetails({ email, contact }: ContactDetailsProps) {
  return (
    <div className="contact-details">
      <p className="contact-details__email">
        <span className="contact-details__label">Email:</span> {email}
      </p>
      <p className="contact-details__phone">
        <span className="contact-details__label">Phone:</span> {contact.phone}
      </p>
      <p className="contact-details__location">
        <span className="contact-details__label">Location:</span>{' '}
        {contact.location}
      </p>
    </div>
  )
}
