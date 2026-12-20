# Лаб 16 — Тест дизайны хүснэгт (Хэсэг 1)

## 1. Equivalence partitioning — ангиуд

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|------|-----|------------------|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|------|----------|-----------------|
| F1 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F2 | Энгийн өдөр | weekend = false | суурь үнэ өөрчлөгдөхгүй |
| F3 | Амралтын өдөр | weekend = true | суурь * 120 / 100 (+20%) |
| F4 | Жижиг бүлэг | 1 <= groupSize <= 9 | хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | нэмэгдлийн дараах үнэ * 85 / 100 (-15%) |
| F6 | Хосолсон | weekend + groupSize >= 10 | эхлээд +20%, дараа нь -15% (10000 -> 12000 -> 10200) |
| F7 | Үнэгүй тасалбар | суурь 0 (0-5 нас) | ямар ч нөхцөлд 0 |
| F8 | Хүчингүй нас | age < 0 эсвэл > 120 | finalPrice ч IllegalArgumentException |

## 2. Boundary value analysis

| Зааг | Тестлэх утгууд | Яагаад |
|------|----------------|--------|
| -1 / 0 | -1, 0 | Хүчингүй/багачуудын зааг |
| 5 / 6 | 5, 6 | Багачууд/хүүхдийн зааг |
| 17 / 18 | 17, 18 | Хүүхэд/том хүний зааг |
| 64 / 65 | 64, 65 | Том хүн/ахмадын зааг |
| 120 / 121 | 120, 121 | Ахмад/хүчингүй дээдийн зааг |
| 0 / 1 (groupSize) | 0, 1 | Хүчингүй/хүчинтэй бүлэг |
| 9 / 10 (groupSize) | 9, 10 | Хөнгөлөлт эхлэх зааг |
| weekend | false, true | Нэмэгдлийн асаалт, суурь 0 үед |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T1 | basePrice(-1) | IllegalArgumentException | E1 |
| T2 | basePrice(121) | IllegalArgumentException | E6 |
| T3 | basePrice(0) | 0 | E2 |
| T4 | basePrice(5) | 0 | E2/E3 |
| T5 | basePrice(6) | 5000 | E2/E3 |
| T6 | basePrice(17) | 5000 | E3/E4 |
| T7 | basePrice(18) | 10000 | E3/E4 |
| T8 | basePrice(64) | 10000 | E4/E5 |
| T9 | basePrice(65) | 4000 | E4/E5 |
| T10 | basePrice(120) | 4000 | E5/E6 |
| T11 | finalPrice(30, false, 0) | IllegalArgumentException | F1 |
| T12 | finalPrice(30, false, -1) | IllegalArgumentException | F1 |
| T13 | finalPrice(30, false, 1) | 10000 | F2, F4 |
| T14 | finalPrice(30, true, 1) | 12000 | F3 |
| T15 | finalPrice(12, true, 1) | 6000 | F3 |
| T16 | finalPrice(70, true, 1) | 4800 | F3 |
| T17 | finalPrice(3, true, 1) | 0 | F7 |
| T18 | finalPrice(30, false, 9) | 10000 | F4/F5 зааг |
| T19 | finalPrice(30, false, 10) | 8500 | F4/F5 зааг |
| T20 | finalPrice(30, true, 9) | 12000 | F3 + F4 |
| T21 | finalPrice(30, true, 10) | 10200 | F6 |

Хүлээгдэх үр дүнг СПЕЦИФИКАЦИАС тооцсон, кодоос биш.