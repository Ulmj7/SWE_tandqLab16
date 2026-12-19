# Лаб 16 — Git workflow, PR review, CI

    Оюутан — Г. Үлэмж
    Оюутны код — B232270805

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Энэ репозиторийн Лаб 16 даалгавар нь кино театрын `TicketPricing` логикийг
спецификациас тестэлж, алдааг засаж, мутацын тестээр тестийн чанарыг хэмжинэ.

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

## Ажлын урсгал

Feature branch → PR → ногоон CI → checklist review → merge.
Үнэлгээний тохиолдлуудыг код бичихээс өмнө спецификациас гаргасан. [EP/BVA тест дизайн](test-design.md)

## Review

PR бүрийг [review-checklist.md](review-checklist.md)-ийн дагуу шалгана.
Г. Үлэмжийн хоёр PR-д өгсөн review болон мөрийн саналуудыг
[оюутны review](results/lab16.md#оюутны-review)-д хадгалсан.
AI-ийн дотоод шалгалт, оюутны хийсэн ажил болон хэмжилтийн эх үүсвэрийг
[лабораторийн үр дүнд](results/lab16.md) тэмдэглэсэн.

## Хэсэг 1 — Хамгаалагдсан `main`

`Protect main` дүрэм `refs/heads/main`-д үйлчилнэ. Өөрчлөлт PR-аар орж,
`build` шалгалт заавал амжилттай болж, PR салбар `main`-ийн сүүлийн
өөрчлөлтийг агуулна. Ганцаарчилсан горимд GitHub-ийн шаарддаг approval-ийн
тоо 0. Force push хориглосон бөгөөд bypass жагсаалт хоосон.
[GitHub ruleset](https://github.com/Ulmj7/SWE_tandqLab16/rules/29905358)

## Хэсэг 2–3 — Спецификацийн тест, үнийн засвар, PIT

PR #1-д засварын өмнөх 21 тестээс 3 нь унасан. Үнэгүй тасалбарын дээд насыг 5,
ахмадын доод насыг 65 болгож, амралтын өдрийн нэмэгдлийг 20% болгосны дараа
21 тест бүгд тэнцсэн. [Улаан commit](https://github.com/Ulmj7/SWE_tandqLab16/commit/7d0dd9c962245d967caffa9b4f9b3adf474b62d8) · [PR #1](https://github.com/Ulmj7/SWE_tandqLab16/pull/1)

PR #2-д `basePrice(0)` тестээр үлдсэн заагийн мутацыг илрүүлсэн. Бүлгийн
хэмжээний зааг болон амралтын өдрийн үнийн тестүүдийг нэмж, PIT-ийн үр дүнг
31/32 (97%)-аас 32/32 (100%) болгосон. PR #2-ыг PR #1-ийн салбарт нэгтгэсэн.
[PR #2](https://github.com/Ulmj7/SWE_tandqLab16/pull/2)

## Хэсэг 4 — Шалгалтын үр дүн

| Үе | JUnit | JaCoCo мөр | PIT |
| --- | --- | --- | --- |
| Эхний хэмжилт | [8/8 амжилттай](results/mvn-verify-start.txt) | [18/18 (100%)](results/jacoco-start.csv) | [23/31 (74%)](results/pit-start.txt) |
| Спецификацийн тест нэмсний дараа | [18/21 амжилттай](results/mvn-test-red.txt) | — | — |
| Үнийн засварын дараа | 21/21 амжилттай | 18/18 (100%) | 31/32 (97%) |
| Эцсийн локал шалгалт | [29/29 амжилттай](results/mvn-verify-final.txt) | [18/18 (100%)](results/jacoco-final.csv) | [32/32 (100%)](results/pit-final.txt) |

Эцсийн локал шалгалтаар Checkstyle-ийн зөрчил 0, JaCoCo салбарын хамралт
16/16 байв. Гурван алдааны хүлээгдсэн ба бодит утга, PIT хэмжилтийг
[results/lab16.md](results/lab16.md)-д хадгалсан.
CI-ийн ажиллуулалтыг [GitHub Actions](https://github.com/Ulmj7/SWE_tandqLab16/actions)-оос шалгана.

## Хийсэн ажлын бүртгэл

- **Оюутны ажил.** `feature/spec-tests` салбарт оруулсан EP/BVA тест дизайныг ашиглав.
  [Тест дизайны commit](https://github.com/Ulmj7/SWE_tandqLab16/commit/c55683cf5ad7da3c31f82166cad08180ce649528)
- **AI-ийн тусламж.** Cindy JUnit тест нэмж, үнийн гурван алдааг засаж, Maven,
  JaCoCo, PIT-ийн шалгалтыг ажиллуулан гаралтыг хадгалсан. [Үр дүн ба дотоод шалгалт](results/lab16.md)

## Дүгнэлт

Эхний тестүүд бүх мөрийг хамарсан ч үнийн гурван зөрүүг илрүүлээгүй.
Спецификацийн зааг болон үнийн дүнг шууд шалгаснаар зөрүүг илрүүлсэн.
PIT-ийн хэмжилтээр 0 насны тест дутуу байгааг тогтоож, нэмэлт тестээр баталгаажуулсан.

Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.
