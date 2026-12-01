# SmartXerox Pricing Service API

Base URL: `http://localhost:8083/api/v1/pricing`

## Quote calculation
`POST /quote` — public and stateless.

Request:
```json
{
  "shopId": "00000000-0000-0000-0000-000000000001",
  "pageCount": 10,
  "copies": 2,
  "selectedPageCount": 6,
  "paperSize": "A4",
  "sides": "DUPLEX",
  "color": false
}
```
`selectedPageCount` is optional and defaults to all document pages. It represents the number of pages selected for printing, not the source PDF page count.

Calculation:
- Impressions = selected pages × copies
- Simplex sheets = selected pages × copies
- Duplex sheets = ceil(selected pages ÷ 2) × copies
- Printing = impressions × B&W or color rate × size multiplier
- Paper = sheets × paper rate × size multiplier
- Tax = subtotal × configured tax percent
- Total = printing + paper + tax

Quote responses include each amount and physical page/sheet counts.

## Pricing profiles
`GET /profiles/{shopId}` — public. Returns saved shop rates or the development defaults.

`PUT /profiles/{shopId}` — requires `X-Pricing-Admin-Key`.

Request:
```json
{
  "currency": "INR",
  "bwInkPerPage": 0.50,
  "colorInkPerPage": 3.00,
  "paperPerA4Sheet": 0.50,
  "a3Multiplier": 2.00,
  "taxPercent": 0
}
```

Default rates: B&W ₹0.50/page, color ₹3.00/page, paper ₹0.50/sheet, A3 multiplier 2.00, tax 0%. These are placeholders and must be configured per shop.

## Security
Only profile updates require the admin key. Quote calculation and profile retrieval are public. If the admin key is not configured, profile mutation fails closed with HTTP 503.
