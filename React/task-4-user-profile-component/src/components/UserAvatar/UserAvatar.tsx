import { useState } from 'react'

interface UserAvatarProps {
  src: string
  name: string
}

export function UserAvatar({ src, name }: UserAvatarProps) {
  const [imgError, setImgError] = useState(false)
  const initials = name
    .split(' ')
    .map((n) => n[0])
    .join('')
    .toUpperCase()
    .slice(0, 2)

  if (imgError || !src) {
    return (
      <div className="avatar avatar--fallback" aria-label={`${name} avatar`}>
        {initials}
      </div>
    )
  }

  return (
    <img
      className="avatar"
      src={src}
      alt={`${name} avatar`}
      onError={() => setImgError(true)}
    />
  )
}
