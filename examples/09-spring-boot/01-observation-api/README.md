# Micrometer Observation API
---

Spring utilizes Micrometer API, which is an observability facade. The Spring code includes _Observation_s, and we hook into that
by providing a `ObservationHandler` which emits spans.