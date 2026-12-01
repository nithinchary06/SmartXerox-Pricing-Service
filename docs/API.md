# SmartXerox Pricing Service API

Base URL: http://localhost:8083/api/v1/pricing

- POST /quote — calculate an order quote
- GET /profiles/{shopId} — retrieve shop pricing profile
- PUT /profiles/{shopId} — configure pricing profile (admin key required)
- GET /health — public health endpoint

Pricing is calculated from selected pages, copies, print mode, paper size, and simplex/duplex. The quote returns a breakdown of printing, paper, tax, and total.
