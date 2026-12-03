# Complete API Test Automation Package Structure

## 📦 New Package Organization

```
src/test/java/
│
├── com/api/
│   ├── copilot/                          # Copilot APIs (10 endpoints)
│   │   ├── endpoints/
│   │   │   └── CopilotEndpoints.java
│   │   ├── payloads/
│   │   │   ├── CigDetailsPayload.java
│   │   │   ├── MechanicsDetailsPayload.java
│   │   │   ├── MechanicsWithHhdDetailsPayload.java
│   │   │   ├── FoundationPayload.java
│   │   │   ├── CategoryFinancialSummaryPayload.java
│   │   │   ├── BaseVelocityShelfPricePayload.java
│   │   │   ├── PrePostPantryPayload.java
│   │   │   ├── PromoCadencePayload.java
│   │   │   ├── CrossDivisionYoyPayload.java
│   │   │   └── VelocityRecoveryPayload.java
│   │   ├── models/
│   │   │   ├── CopilotResponse.java
│   │   │   └── CopilotError.java
│   │   └── tests/
│   │       ├── CopilotGetCigDetailsTest.java
│   │       ├── CopilotGetMechanicsDetailsTest.java
│   │       ├── CopilotGetMechanicsWithHhdDetailsTest.java
│   │       ├── CopilotGetFoundationTest.java
│   │       ├── CopilotGetCategoryFinancialSummaryTest.java
│   │       ├── CopilotGetBaseVelocityShelfPriceTest.java
│   │       ├── CopilotGetPrePostPantryTest.java
│   │       ├── CopilotGetPromoCadenceTest.java
│   │       ├── CopilotGetCrossDivisionYoyTest.java
│   │       └── CopilotGetVelocityRecoveryTest.java
│   │
│   ├── metric/                           # Metric APIs (3 endpoints)
│   │   ├── endpoints/
│   │   │   └── MetricEndpoints.java
│   │   ├── payloads/
│   │   │   ├── TopCardsKpiPayload.java
│   │   │   ├── WeeklyPerformanceChartPayload.java
│   │   │   └── ActivePromotionsListPayload.java
│   │   ├── models/
│   │   │   └── MetricResponse.java
│   │   └── tests/
│   │       ├── MetricGetTopCardsKpiTest.java
│   │       ├── MetricGetWeeklyPerformanceChartTest.java
│   │       └── MetricGetActivePromotionsListTest.java
│   │
│   ├── qsmanager/                       # QSManager APIs (5 endpoints)
│   │   ├── endpoints/
│   │   │   └── QSManagerEndpoints.java
│   │   ├── payloads/
│   │   │   ├── QSManagerAddPayload.java
│   │   │   ├── QSManagerUpdatePayload.java
│   │   │   ├── QSManagerDeletePayload.java
│   │   │   └── QSManagerGetPayload.java
│   │   ├── models/
│   │   │   └── QSManagerResponse.java
│   │   └── tests/
│   │       ├── QSManagerAddTest.java
│   │       ├── QSManagerUpdateTest.java
│   │       ├── QSManagerDeleteTest.java
│   │       ├── QSManagerGetTest.java
│   │       └── QSManagerGetAllTest.java
│   │
│   ├── promo/                            # Promo APIs (4 endpoints)
│   │   ├── endpoints/
│   │   │   └── PromoEndpoints.java
│   │   ├── payloads/
│   │   │   ├── PromoTopCardPayload.java
│   │   │   ├── PromoSegmentBreakdownPayload.java
│   │   │   ├── PromoStoreClusterDetailsPayload.java
│   │   │   └── PromoWeeklyPerformanceChartPayload.java
│   │   ├── models/
│   │   │   └── PromoResponse.java
│   │   └── tests/
│   │       ├── PromoGetTopCardTest.java
│   │       ├── PromoGetSegmentBreakdownTest.java
│   │       ├── PromoGetStoreClusterDetailsTest.java
│   │       └── PromoGetWeeklyChartTest.java
│   │
│   ├── cigs/                             # CIGs APIs (10 endpoints)
│   │   ├── endpoints/
│   │   │   └── CigsEndpoints.java
│   │   ├── payloads/
│   │   │   ├── CigPromoTableDetailsPayload.java
│   │   │   ├── CigBarChartPayload.java
│   │   │   ├── CigLineChartPayload.java
│   │   │   ├── CigTopCardsKpiPayload.java
│   │   │   ├── CigTacticWiseDetailsPayload.java
│   │   │   ├── CigTacticWiseWithHhdPayload.java
│   │   │   └── CigVarianceDataPayload.java
│   │   ├── models/
│   │   │   └── CigsResponse.java
│   │   └── tests/
│   │       ├── CigPromoTableDetailsTest.java
│   │       ├── CigBarChartTest.java
│   │       ├── CigLineChartTest.java
│   │       ├── CigTopCardsKpiTest.java
│   │       ├── CigTacticWiseDetailsTest.java
│   │       ├── CigTacticWiseWithHhdTest.java
│   │       └── CigVarianceDataTest.java
│   │
│   ├── nationalwisecigs/                 # National Wise CIGs APIs (2 endpoints)
│   │   ├── endpoints/
│   │   │   └── NationalWiseCigsEndpoints.java
│   │   ├── payloads/
│   │   │   ├── TabularDetailsPayload.java
│   │   │   └── Top10CigsPerDivisionPayload.java
│   │   ├── models/
│   │   │   └── NationalWiseCigsResponse.java
│   │   └── tests/
│   │       ├── NationalWiseCigsTabularDetailsTest.java
│   │       └── NationalWiseCigsTop10Test.java
│   │
│   ├── f2/                               # F2 APIs (18 endpoints)
│   │   ├── endpoints/
│   │   │   └── F2Endpoints.java
│   │   ├── payloads/
│   │   │   ├── F2IntakePayload.java
│   │   │   ├── F2GateAPayload.java
│   │   │   ├── F2GateBPayload.java
│   │   │   ├── F2GateCPayload.java
│   │   │   ├── F2MeasurementPayload.java
│   │   │   └── ... (other F2 payloads)
│   │   ├── models/
│   │   │   └── F2Response.java
│   │   └── tests/
│   │       ├── F2IntakeTest.java
│   │       ├── F2GateATest.java
│   │       ├── F2GateBTest.java
│   │       ├── F2GateCTest.java
│   │       └── ... (other F2 tests)
│   │
│   ├── f5/                               # F5 APIs (9+ endpoints)
│   │   ├── endpoints/
│   │   │   └── F5Endpoints.java
│   │   ├── payloads/
│   │   │   ├── F5CoreBundlePayload.java
│   │   │   ├── F5RunPullPayload.java
│   │   │   ├── F5RunModulesPayload.java
│   │   │   └── ... (other F5 payloads)
│   │   ├── models/
│   │   │   └── F5Response.java
│   │   └── tests/
│   │       ├── F5CoreBundleTest.java
│   │       ├── F5RunPullTest.java
│   │       ├── F5RunModulesTest.java
│   │       └── ... (other F5 tests)
│   │
│   └── shared/                           # Shared utilities
│       ├── base/
│       │   └── BaseApiTest.java
│       ├── builders/
│       │   ├── PayloadBuilder.java
│       │   └── RequestBuilder.java
│       ├── clients/
│       │   └── ApiClient.java
│       ├── validators/
│       │   ├── ResponseValidator.java
│       │   └── StatusCodeValidator.java
│       ├── config/
│       │   └── ApiConfig.java
│       └── enums/
│           ├── ApiEnvironment.java
│           └── HttpMethod.java
│
├── utilities/                            # Legacy utilities (keep for backwards compatibility)
│   ├── APIConstants.java
│   ├── BaseTest.java
│   ├── APIClient.java
│   ├── ResponseValidator.java
│   └── TestDataBuilder.java
│
└── Copilot_APIs/                        # Legacy test folders (can be deprecated)
    F2_APIs/
    F5_APIs/
```

---

## 🎯 Package Strategy

### By API Group
Each API group (copilot, metric, promo, cigs, f2, f5) has:
- **endpoints/**: Constants for API endpoints
- **payloads/**: Request payload builder classes
- **models/**: Response model classes
- **tests/**: Test classes for each endpoint

### Shared Components
- **BaseApiTest**: Common test setup & teardown
- **PayloadBuilder**: Generic payload builder
- **RequestBuilder**: Generic request builder
- **ApiClient**: Reusable API client
- **Validators**: Common validation methods
- **Config**: API configuration (base URL, auth, etc.)

---

## 💡 Benefits

1. **Scalability**: Easy to add new APIs without cluttering main folder
2. **Maintainability**: Related code grouped together
3. **Reusability**: Shared utilities can be used across all APIs
4. **Organization**: Clear structure for new team members
5. **Modularity**: Each API is independent

---

## 🚀 Migration Path

1. **Phase 1**: Create new package structure (this file)
2. **Phase 2**: Create payload classes for each API
3. **Phase 3**: Create test classes using new structure
4. **Phase 4**: Migrate existing tests one API group at a time
5. **Phase 5**: Deprecate old folder structure (Copilot_APIs/, F2_APIs/, F5_APIs/)

---

## 📊 Summary

| API Group | Endpoints | Payload Classes | Test Classes |
|-----------|-----------|-----------------|--------------|
| Copilot | 10 | 10 | 10 |
| Metric | 3 | 3 | 3 |
| QSManager | 5 | 4 | 5 |
| Promo | 4 | 4 | 4 |
| CIGs | 10 | 7 | 7+ |
| National Wise CIGs | 2 | 2 | 2 |
| F2 | 18 | 10+ | 18 |
| F5 | 9+ | 6+ | 9+ |
| **TOTAL** | **60+** | **46+** | **58+** |

---

## ⚡ Quick Start Commands

### Open in Eclipse:
```
Ctrl+Shift+R → CopilotEndpoints.java
Ctrl+Shift+R → CigDetailsPayload.java
Ctrl+Shift+R → CopilotGetCigDetailsTest.java
```

### Build entire suite:
```bash
mvn clean test
```

### Test single package:
```bash
mvn test -Dtest=com.api.copilot.tests.*
```

### Test specific API:
```bash
mvn test -Dtest=CopilotGetCigDetailsTest
```

---

## 📝 Next Steps

1. Review this structure
2. Confirm you want to proceed with full migration
3. I'll create all endpoint classes
4. I'll create all payload classes
5. I'll create all test classes
