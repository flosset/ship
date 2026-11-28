export type CellType =
  | 'water'
  | 'island'
  | 'ship'
  | 'pirate'
  | 'monster'
  | 'treasure'
  | 'whirlpool';

interface OceanCellProps {
  type: CellType;
  tooltip?: string;
}

const CELL_IMAGES: Partial<Record<CellType, { src: string; alt: string }>> = {
  island: { src: '/island.jpg', alt: 'Island' },
  ship: { src: '/ship.png', alt: 'Columbus Ship' },
  pirate: { src: '/pirateShip.png', alt: 'Pirate Ship' },
};

const CELL_ICONS: Partial<Record<CellType, string>> = {
  treasure: '🪙',
  monster: '🐙',
  whirlpool: '🌀',
};

export function OceanCell({ type, tooltip }: OceanCellProps) {
  const image = CELL_IMAGES[type];
  const icon = CELL_ICONS[type];

  return (
    <div className={`ocean-cell ocean-cell--${type}`} title={tooltip}>
      {image && (
        <img
          src={image.src}
          alt={image.alt}
          className={type === 'island' ? 'cell-bg-img' : 'cell-sprite'}
          draggable={false}
        />
      )}
      {icon && (
        <span className="cell-icon" role="img" aria-label={type}>
          {icon}
        </span>
      )}
    </div>
  );
}
