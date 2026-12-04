---
name: multi-agent-orchestration
description: >-
  Orchestrate multi-agent engineering workflows using native Antigravity primitives
  (invoke_subagent, define_subagent, swarm, run_workflow) across Architect, Researcher,
  Implementer, Reviewer, and QA roles. Use for complex, multi-file, or high-risk tasks
  that benefit from isolated research, parallel implementation, or independent review.
---

# Multi-Agent Orchestration

Ayrıntılı mimari ve rol matrisi için [MULTI_AGENT_WORKFLOW.md](../../../.antigravity/docs/MULTI_AGENT_WORKFLOW.md) belgesine bakın.

## Ne Zaman Kullanılır?

- **Tek dosya / küçük düzeltme:** Alt ajan açma; doğrudan uygula ve kalite kapısından geçir.
- **Geniş kod/belge taraması:** Yerleşik `research` alt ajanını (`invoke_subagent`, `TypeName: "research"`) salt okunur olarak kullan.
- **Çoklu bağımsız iş parçası / dosya grubu:** `run_workflow` veya `swarm` (`workspace: "share"` ile paralel yazıcılar) kullan.
- **Kritik değişiklik incelemesi:** Değişikliği yazmayan bağımsız bir inceleyiciyi `fast-review` veya `panel-majority-vote` becerisiyle görevlendir.

## Standart 5 Rol Akışı

1. **Architect (Koordinatör):** Görevi böl, kabul kriterlerini yaz, izin verilen dosya kapsamını netleştir.
2. **Researcher (`research`):** Kod tabanını ve mevcut yapılandırmaları oku; bağlamı özetle.
3. **Implementer (`self` veya `swarm` worker):** Yalnızca atanan kapsamda değişiklik yap ve birim/sentaks testlerini çalıştır.
4. **Reviewer (`fast-review` / `panel-majority-vote`):** Diff, kabul kriterleri ve test çıktılarını bağımsız olarak denetle (`PASS` / `FAIL`).
5. **QA (`quality-gate-runner`):** `run_quality_gates.ps1` ve regresyon kontrollerini çalıştır; sonuçları kanıtla raporla.

## Doğrulama ve Güvenlik

- Her alt ajan görevinde izin verilen dosya listesi ve tamamlanma kriteri açıkça verilmelidir.
- Alt ajanların çıktısı körü körüne kabul edilmez; koordinatör kalite kapısını ve diff'i doğrular.
- Paralel yazma gereken durumlarda çakışmayı önlemek için `workspace: "share"` veya ayrık dosya sahipliği kullan.
