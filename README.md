# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

    Оюутан — Г. Үлэмж
    Оюутны код — B232270805

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Кино театрын тасалбарын үнийн логик (`TicketPricing`)-ийг спецификациас тестэлж,
илэрсэн гурван алдааг засаж, мутацын тестээр тестийн чанарыг хэмжсэн.

## Урсгал

| Алхам | Үр дүн |
| --- | --- |
| 1. Тест дизайн | [test-design.md](test-design.md)-д EP ангиуд (E1–E6, F1–F5), BVA заагууд, T01–T25 тестийн төлөвлөгөө |
| 2. Репо + CI | `main`-д `Protect main` дүрэм, гурван хаалгатай `mvn -B verify`. Шууд push [GH013-аар татгалзсан](results/direct-push-rejected.txt) |
| 3. [PR #4](https://github.com/Ulmj7/SWE_tandqLab16/pull/4) | Тестийн commit дээр CI ❌, зөвхөн `src/main`-ийг өөрчилсөн засварын commit дээр CI ✅ |
| 4. [PR #5](https://github.com/Ulmj7/SWE_tandqLab16/pull/5) | PIT 31/32 (97%) → 32/32 (100%), `main` руу нэгтгэсэн |
| 5. Review | [review-checklist.md](review-checklist.md)-ийн чиглэлээр PR #4, PR #5-ын кодын мөрөн дээр 6 inline сэтгэгдэл |

PR #1, PR #2 нь анхны оролдлого. PR #1-ийн тест ба засварын commit дээр CI ажиллаагүй,
PR #2 нь `main` биш PR #1-ийн салбарт нэгтгэгдсэн. Иймээс
[PR #3](https://github.com/Ulmj7/SWE_tandqLab16/pull/3)-аар `main`-ийн үнийн код ба тестийг
starter төлөвт буцааж, PR #4-ийн салбарыг starter commit
[`889c925`](https://github.com/Ulmj7/SWE_tandqLab16/commit/889c9256df16b18c71fcfce581aa8d041ee43c3b)-оос шинээр гаргасан.
`main`-д force push хийгээгүй.

## Java болон Maven хувилбар

Гаралтын эх файл [results/versions.txt](results/versions.txt).

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
```

## CI-ийн хаалганууд (`mvn -B verify`)

| Шалгалт | Maven шат | Амжилттай болох нөхцөл |
| --- | --- | --- |
| Checkstyle | `validate` | [`checkstyle.xml`](checkstyle.xml)-ийн зөрчил 0 |
| Surefire | `test` | JUnit тест бүр амжилттай |
| JaCoCo | `verify` | Мөрийн хамралт 80% буюу түүнээс дээш |

`ci` урсгалыг PR, `main` болон `feature/**` салбарын push, гараар эхлүүлэх
`workflow_dispatch` үйлдлээр ажиллахаар тохируулсан.

## Локал ажиллуулах

```bash
mvn verify
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

JaCoCo тайлан `target/site/jacoco/index.html`, PIT тайлан `target/pit-reports/index.html`-д үүснэ.

## Хэсэг 1 — Хамгаалагдсан `main`

[`Protect main`](https://github.com/Ulmj7/SWE_tandqLab16/rules/29905358) дүрэм `refs/heads/main`-д үйлчилнэ.

- Өөрчлөлт зөвхөн PR-аар орно. Ганцаарчилсан горимд approval-ийн тоо 0.
- GitHub Actions-ийн `build` шалгалт амжилттай байх ёстой.
- PR салбар `main`-ийн сүүлийн өөрчлөлтийг агуулсан байх ёстой.
- Force push хориглосон, bypass жагсаалт хоосон.

`main` руу шууд push хийхэд GitHub `GH013` алдаагаар татгалзсан.
[Бүтэн гаралт](results/direct-push-rejected.txt)

```text
$ git push origin HEAD:main
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] HEAD -> main (push declined due to repository rule violations)
```

## Хэсэг 2 — PR #4: тест → улаан → засвар → ногоон

[PR #4](https://github.com/Ulmj7/SWE_tandqLab16/pull/4)-ийн салбарыг starter commit-оос гаргасан.

| Commit | Өөрчлөлт | CI `build` |
| --- | --- | --- |
| [`20683eb`](https://github.com/Ulmj7/SWE_tandqLab16/commit/20683eb0ecccc3bb954bfc3bad2a1f592bc89a7d) тест | Зөвхөн `src/test`. 21 тестээс 3 нь унасан | ❌ [failure](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622836993) |
| [`46c812b`](https://github.com/Ulmj7/SWE_tandqLab16/commit/46c812b481d633cbe930b94edf74268be3fd176f) засвар | Зөвхөн `src/main/java/mn/edu/must/sqat/TicketPricing.java`. 21 тест бүгд амжилттай | ✅ [success](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622927974) |
| [`2c0e413`](https://github.com/Ulmj7/SWE_tandqLab16/commit/2c0e41388f23c7a0b7c6a82c8806ee5e128bf9e9) | `main`-ийн дүрмийн дагуу салбарыг `main`-ээр шинэчилсэн | ✅ [success](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50623005362) |

### Алдааны хүснэгт

| Мөр | Спецификаци | Баригч тест | Expected / but was |
| --- | --- | --- | --- |
| [36](https://github.com/Ulmj7/SWE_tandqLab16/blob/889c9256df16b18c71fcfce581aa8d041ee43c3b/src/main/java/mn/edu/must/sqat/TicketPricing.java#L36): `if (age <= 6)` | 0-5 нас (багачууд) — 0 төгрөг, 6-17 нас (хүүхэд) — 5000 төгрөг | `basePriceAtAgeBoundaries` [6, 5000] | `expected: <5000> but was: <0>` |
| [42](https://github.com/Ulmj7/SWE_tandqLab16/blob/889c9256df16b18c71fcfce581aa8d041ee43c3b/src/main/java/mn/edu/must/sqat/TicketPricing.java#L42): `if (age > 65)` | 65-120 нас (ахмад) — 4000 төгрөг | `basePriceAtAgeBoundaries` [65, 4000] | `expected: <4000> but was: <10000>` |
| [55](https://github.com/Ulmj7/SWE_tandqLab16/blob/889c9256df16b18c71fcfce581aa8d041ee43c3b/src/main/java/mn/edu/must/sqat/TicketPricing.java#L55): `price = price + price / 20;` | weekend үнэн бол суурь үнэ дээр 20% нэмэгдэл | `oneAdultTicketCosts12000OnWeekend` | `expected: <12000> but was: <10500>` |

Мөрийн дугаар нь starter-ийн `TicketPricing.java`-д хамаарна. Expected / but was утгыг
тестийн commit-ын [CI гаралт](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622836993)-аас авсан.
Засварын дараа үнэгүй анги 0–5 нас, ахмадын анги 65 наснаас эхэлж,
амралтын өдрийн нэмэгдэл `price += price * 20 / 100` болсон.

## Хэсэг 3 — PR #5: PIT мутацын тест

[PR #5](https://github.com/Ulmj7/SWE_tandqLab16/pull/5)-ыг `main` руу нэгтгэсэн. Үйлдвэрлэлийн код өөрчлөгдөөгүй.

| Үе | Гаралт | Илэрсэн / нийт мутац |
| --- | --- | --- |
| Тест нэмэхээс өмнө | [results/pit-before.txt](results/pit-before.txt) | 31 / 32 (97%) |
| Тест нэмсний дараа | [results/pit-after.txt](results/pit-after.txt) | 32 / 32 (100%) |

`basePrice`-ийн `if (age < 0 || age > 120)` мөрөнд `age < 0` → `age <= 0` заагийн мутац
амьд үлдсэн. Уг мутац 0 насыг хүчингүй болгодог. `newbornTicketIsFree` тест (T02)
`basePrice(0) = 0` гэж шалгаж түүнийг илрүүлсэн. Мөн 9, 10, 11 хүний бүлгийн тестүүдийг
(T14, T18–T23) ажлын болон амралтын өдрөөр нэмсэн.

## Хэсэг 4 — Шалгалтын үр дүн

| Үе | JUnit | JaCoCo мөр | PIT |
| --- | --- | --- | --- |
| Эхний хэмжилт | [8/8](results/mvn-verify-start.txt) | [18/18 (100%)](results/jacoco-start.csv) | [23/31 (74%)](results/pit-start.txt) |
| PR #4 тестийн commit | [18/21](results/mvn-test-red.txt), [CI ❌](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622836993) | — | — |
| PR #4 засварын commit | 21/21, [CI ✅](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622927974) | 18/18 (100%) | [31/32 (97%)](results/pit-before.txt) |
| PR #5 | [29/29](results/mvn-verify-final.txt), [CI ✅](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50623367981) | [18/18 (100%)](results/jacoco-final.csv) | [32/32 (100%)](results/pit-after.txt) |

Эцсийн шалгалтаар Checkstyle-ийн зөрчил 0, JaCoCo салбарын хамралт 16/16 байв.
[Хэмжилтийн тайлан](results/lab16.md)

## Review

PR бүрийг CI ногоон болсны дараа [review-checklist.md](review-checklist.md)-ийн чиглэлээр шалгаж,
олдворыг PR-ын кодын мөрөн дээр inline сэтгэгдэл болгон бичсэн.

| PR | Мөр | Чеклист | Сэтгэгдэл |
| --- | --- | --- | --- |
| #4 | `TicketPricing.java` 33–39 | 1. Зөв байдал | [Насны хоёр заагийн алдааг зассан](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#discussion_r4992872418) |
| #4 | `TicketPricing.java` 52 | 1. Зөв байдал | [`price / 20` нь 5% байсныг 20% болгосон](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#discussion_r4992872422) |
| #4 | `TicketPricingTest.java` 46 | 1. Зөв байдал | [5, 6 ба 64, 65 насыг тусад нь шалгасан](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#discussion_r4992872426) |
| #4 | `TicketPricingTest.java` 78 | 2. Тестүүд | [Яг үнийн дүнг шалгадаг болсон](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#discussion_r4992872429) |
| #5 | `TicketPricingTest.java` 47 | 1. Зөв байдал | [0 насны тест дутуу байсан](https://github.com/Ulmj7/SWE_tandqLab16/pull/5#discussion_r4992883249) |
| #5 | `TicketPricingTest.java` 88 | 3. Уншигдах байдал | [10 хүний бүлгийг `CsvSource`-д оруулах санал](https://github.com/Ulmj7/SWE_tandqLab16/pull/5#discussion_r4992883257) |

Ерөнхий review: [PR #4](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#pullrequestreview-6430083960) ·
[PR #5](https://github.com/Ulmj7/SWE_tandqLab16/pull/5#pullrequestreview-6430095908)

## Хийсэн ажлын бүртгэл

- **Оюутан (Г. Үлэмж).** EP/BVA тест дизайныг гаргаж `feature/spec-tests` салбарт оруулсан.
  [Тест дизайны commit](https://github.com/Ulmj7/SWE_tandqLab16/commit/c55683cf5ad7da3c31f82166cad08180ce649528)
  Үнийн засвар ба PIT-ийн PR-уудын ерөнхий review, мөрийн сэтгэгдлүүдийг бичсэн.
- **AI (Cindy).** Тест дизайнаас JUnit тест бичиж, үнийн гурван алдааг засаж, Maven, JaCoCo,
  PIT-ийг ажиллуулсан. Багшийн үнэлгээний дараа PR #3–#6-г үүсгэж, шууд push-ийн GH013 гаралтыг хадгалсан.
  Оюутны бичсэн review-ийн текстийг PR #4, PR #5-ын кодын мөрөн дээр байршуулж, чеклистийн
  чиглэлийн шошго нэмсэн. README-ийн алдааны хүснэгт ба дүгнэлтийн эхийг бэлтгэсэн.

## Дүгнэлт

Эхлэлийн 8 тест мөрийн 100% хамралттай, бүгд ногоон байсан ч ангийн дундах утгыг л шалгадаг тул үнийн гурван алдааг илрүүлээгүй.
EP/BVA-аар 5/6, 64/65 гэх мэт ангийн заагийг сонгож, хүлээгдэх үр дүнг кодоос биш спецификациас тооцсон нь насны хоёр off-by-one алдааг илрүүлсэн.
Амралтын өдөр «үнэ нэмэгддэг» гэсэн сул assert-ийг яг 12000 төгрөг гэж шалгадаг болгосноор 20%-ийн оронд 5% нэмдэг алдаа илэрсэн.
Starter commit-оос гаргасан PR #4-т тестийн commit дээр CI улаан болж, зөвхөн үйлдвэрлэлийн кодыг өөрчилсөн засварын commit дээр ногоон болсон нь тест алдааг барьж, засвар түүнийг шийдсэнийг нотолсон.
Анхны PR #1-д тест ба засварын commit дээр CI ажиллаагүй байсан тул commit бүрийг тусад нь push хийж, үр дүнг нь PR-ын Checks-д харуулах нь чухал болохыг тогтоосон.
Хамгаалагдсан `main` салбар шууд push-ийг GH013 алдаагаар татгалзсан тул өөрчлөлт бүр PR болон ногоон build-ээр л орсон.
Мөр, салбарын хамралт 100% байхад ч PIT нь 0 насны заагийн мутац амьд үлдэж байгааг илрүүлсэн бөгөөд мутацын оноо 97% байв.
`basePrice(0)` болон 9, 10, 11 хүний бүлгийн тестүүдийг нэмснээр үйлдвэрлэлийн кодыг өөрчлөхгүйгээр мутацын оноо 100% болсон.
Хамралт нь аль мөр ажилласныг, мутацын оноо нь тест алдааг хэр барьж чадахыг хэмждэг тул хоёуланг нь хамт ашиглах хэрэгтэй гэдэг нь энэ ажлаар харагдсан.
