# Flower Backend Hexagonal API

Spring Boot 기반의 **헥사고날 아키텍처 샘플 백엔드**입니다.

## 목적
- Android Compose 앱과 Windows Admin Desktop(Compose Multiplatform)이 공통으로 호출할 REST API 서버
- `product`, `inventory`, `sale`, `label` 유스케이스를 헥사고날 구조로 분리
- 프론트 기술과 무관하게 도메인 규칙을 백엔드에 유지

## 패키지 원칙
```text
com.flower.inventory
├── common
├── product
│   ├── domain
│   ├── application
│   │   ├── port/in
│   │   ├── port/out
│   │   └── service
│   └── adapter
│       ├── in/api
│       └── out/persistence
├── inventory
├── sale
└── label
```

## 포함 유스케이스
- Product
  - 상품 등록
  - 상품 검색
  - 바코드 조회
- Inventory
  - 현재 재고 조회
  - 입고
  - 출고/폐기
  - 재고 조정
  - 재고 이력 조회
- Sale
  - 판매 생성
  - 판매 상세 조회
- Label
  - 라벨 데이터 조회
  - 라벨 출력 이력 저장

## 실행
```bash
./gradlew bootRun
```

기본 주소:
- API: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`

## 예시 API
### 상품 등록
```bash
curl -X POST http://localhost:8080/api/products   -H "Content-Type: application/json"   -d '{
    "name": "스투키 중형",
    "category": "PLANT",
    "purchasePrice": 5000,
    "salePrice": 12000,
    "unit": "EA",
    "description": "실내 공기정화 식물"
  }'
```

### 입고 처리
```bash
curl -X POST http://localhost:8080/api/inventories/inbound   -H "Content-Type: application/json"   -d '{
    "productId": 1,
    "qty": 10,
    "reason": "초기 입고"
  }'
```

### 판매 생성
```bash
curl -X POST http://localhost:8080/api/sales   -H "Content-Type: application/json"   -d '{
    "items": [
      {"barcode": "PLT-000001", "qty": 2}
    ],
    "discountAmount": 1000,
    "paymentMethod": "CASH",
    "createdBy": "admin"
  }'
```

## 프론트 연결 방향
- Android Compose: 스캔/판매/입고/출고
- Windows Admin Desktop Compose: 상품 관리/재고 현황/라벨 출력/이력 조회
- Compose Web: 추후 관리자 일부 화면 확장
