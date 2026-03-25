# Flower Frontend Compose Multiplatform

이 프로젝트는 `backend/`의 Spring Boot 헥사고날 API를 호출하는 **Compose Multiplatform 프론트엔드 멀티모듈 샘플**입니다.

## 목표
- Android 현장 앱과 Windows Admin Desktop을 **모두 Compose 기반**으로 통일
- 공통 모델 / 네트워크 / 디자인 시스템 / feature 단위 UI를 분리
- 1차는 `Android + Desktop`, 2차는 필요 시 `Web` 타깃을 추가할 수 있도록 구조를 준비

## 모듈 구조
```text
frontend-compose/
├── composeApp            # Android app + Desktop app 엔트리
├── core:model            # API DTO, enum, 공통 모델
├── core:network          # Ktor API client, 플랫폼별 base URL / HttpClient
├── core:ui               # 테마, 공통 컴포넌트
├── feature:product       # 상품 조회/등록 화면 및 repository
├── feature:inventory     # 재고 조회/입고/출고/조정 화면 및 repository
├── feature:sale          # 판매 생성/상세 조회 화면 및 repository
└── feature:label         # 라벨 조회/출력 기록 화면 및 repository
```

## 기본 실행 타깃
- Android: Compose app
- Desktop: Windows Admin 용 Compose Desktop

## 기본 서버 주소
- Android 기본값: `http://10.0.2.2:8080`
- Desktop 기본값: `http://localhost:8080`

상단의 Base URL 입력칸에서 실제 서버 주소로 변경할 수 있습니다.

## 백엔드 API 전제
이 프론트는 루트의 `backend/` 프로젝트 API 형태를 기준으로 맞춰져 있습니다.
- `POST /api/products`
- `GET /api/products`
- `GET /api/products/barcode/{barcode}`
- `GET /api/inventories/{productId}`
- `GET /api/inventories/{productId}/transactions`
- `POST /api/inventories/inbound`
- `POST /api/inventories/outbound`
- `POST /api/inventories/adjust`
- `POST /api/sales`
- `GET /api/sales/{saleId}`
- `GET /api/labels/{productId}`
- `POST /api/labels/print-history`

## 권장 개발 순서
1. `backend/`를 먼저 실행
2. `frontend-compose/composeApp` Android 또는 Desktop 실행
3. Product 화면에서 상품 등록/조회 연동 확인
4. Inventory / Sale / Label 순서로 검증

## 참고
- Compose Multiplatform 최신 릴리스는 Kotlin 최신 버전과 호환되며, Compose Compiler Gradle plugin은 Kotlin Multiplatform plugin과 같은 버전으로 적용해야 합니다. 또한 Compose Multiplatform은 Android/iOS/Desktop이 안정적이고 Web 타깃은 Beta 상태입니다. citeturn754264view1turn897834search11
- Compose Multiplatform 1.9.3 이상은 AGP 9.0.0을 지원하며, 장기적으로는 dedicated Android application module 구조를 권장합니다. 이 샘플은 그 방향에 맞춰 `composeApp`을 별도 Android application 모듈로 두었습니다. citeturn754264view0
- Kotlin 2.2.20 계열은 Gradle 7.6.3–8.14, AGP 7.3.1–8.11.1 범위를 공식 호환 대상으로 안내합니다. citeturn910132search1
- Ktor는 3.4.1 릴리스를 제공하고 있으며, 이 샘플은 최신 클라이언트 API 구성을 기준으로 했습니다. citeturn621487view0turn717223search1
