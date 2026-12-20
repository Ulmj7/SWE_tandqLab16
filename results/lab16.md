# Лаб 16 — Тестийн үр дүн

## Эхний хэмжилт

Starter commit `889c925` дээр хадгалсан [Maven үр дүн](mvn-verify-start.txt)-д 8 тест амжилттай ажилласан.
[JaCoCo](jacoco-start.csv)-д мөрийн хамралт 18/18 (100%), салбарын хамралт 15/16 (93.75%) байв.
[PIT](pit-start.txt) 31 мутацын 23-ыг илрүүлсэн (74%).

## PR #3 — Үнийн код ба тестийг starter төлөвт буцаах

PR #1-ийн тест ба засварын commit дээр CI ажиллаагүй тул улаан build харагдаагүй.
`main`-д засвар орсон байсан тул starter commit-оос гаргасан шинэ PR засагдсан кодыг шалгаж,
улаан болох боломжгүй байв. [PR #3](https://github.com/Ulmj7/SWE_tandqLab16/pull/3)
`TicketPricing.java`, `TicketPricingTest.java`-г starter төлөвт буцааж,
[CI ✅](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622723519)-тэй нэгтгэгдсэн.
Force push хийгээгүй тул PR #1, PR #2-ын түүх хадгалагдсан.

Энэ commit-ыг `main` руу шууд push хийхэд `GH013` алдаагаар татгалзсан.
[Шууд push-ийн гаралт](direct-push-rejected.txt)

## PR #4 — Спецификацийн тест ба засвар

[PR #4](https://github.com/Ulmj7/SWE_tandqLab16/pull/4)-ийн салбарыг starter commit `889c925`-оос гаргасан.

| Commit | Өөрчлөгдсөн файл | CI `build` | JUnit |
| --- | --- | --- | --- |
| `20683eb` | `src/test/java/mn/edu/must/sqat/TicketPricingTest.java` | ❌ [failure](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622836993) | 21 тестээс 3 унасан |
| `46c812b` | `src/main/java/mn/edu/must/sqat/TicketPricing.java` | ✅ [success](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50622927974) | 21/21 |
| `2c0e413` | `main`-ээс шинэчилсэн merge | ✅ [success](https://github.com/Ulmj7/SWE_tandqLab16/actions/runs/50623005362) | 21/21 |

Тестийн commit дээр локал [Maven-ийн улаан гаралт](mvn-test-red.txt)-д ч 21 тестээс 3 нь унасан.

| Дуудлага | Хүлээгдсэн, ₮ | Бодит, ₮ | Олдвор |
| --- | ---: | ---: | --- |
| `basePrice(6)` | 5000 | 0 | Үнэгүй ангид 6 насыг оруулсан. |
| `basePrice(65)` | 4000 | 10000 | Ахмадын үнийг 66 наснаас хэрэглэсэн. |
| `finalPrice(30, true, 1)` | 12000 | 10500 | `price / 20` нь 5%-ийн нэмэгдэл тооцсон. |

Засвараар үнэгүй ангийг 0–5 насанд, ахмадын ангийг 65–120 насанд хэрэглэж,
амралтын өдрийн нэмэгдлийг `price * 20 / 100`-аар тооцсон.
Засварын дараа локал `mvn -B verify` амжилттай дууссан. Checkstyle 0 зөрчилтэй,
21 тест бүгд амжилттай, JaCoCo мөрийн хамралт 18/18, салбарын хамралт 16/16 байв.

## PR #5 — PIT мутацын тест

[PR #5](https://github.com/Ulmj7/SWE_tandqLab16/pull/5)-ыг `main` руу нэгтгэсэн.

| Үе | Гаралт | Илэрсэн / нийт мутац | PIT үнэлгээ |
| --- | --- | ---: | ---: |
| Эхний хэмжилт | [pit-start.txt](pit-start.txt) | 23 / 31 | 74% |
| PR #4-ийн дараа, тест нэмэхээс өмнө | [pit-before.txt](pit-before.txt) | 31 / 32 | 97% |
| PR #5-ын тестийн дараа | [pit-after.txt](pit-after.txt) | 32 / 32 | 100% |

PR #4-ийн дараа `basePrice` дахь `age < 0` нөхцөлийн `ConditionalsBoundaryMutator` мутац амьд үлдсэн.
Уг мутац 0 насыг хүчингүй болгодог. `newbornTicketIsFree` тест 0 насанд 0 ₮ хүлээж
энэ мутацыг илрүүлсэн. Ажлын болон амралтын өдрүүдэд 9, 10, 11 хүний бүлгийн
үнийг шалгаж, үнэгүй, хүүхэд болон ахмадын суурь үнэд хоёр дүрэм хэрхэн үйлчлэхийг шалгасан.

Эцсийн build-д тест дизайны 25 тохиолдол болон эхлэлийн 4 тест бүгд амжилттай,
Checkstyle 0 зөрчилтэй, JaCoCo мөрийн хамралт 18/18, салбарын хамралт 16/16 байв.
PIT-д хамрагдаагүй мутац 0 байв. Хэмжилтийг Java 17, Maven 3.10.0 ашиглан хийсэн.
[Maven-ийн эцсийн гаралт](mvn-verify-final.txt) · [JaCoCo CSV](jacoco-final.csv)

Хадгалсан Maven ба PIT гаралтуудад локал замуудыг `<repo>`, `<maven-repository>` гэж товчилсон.

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

## Review

PR #3-т 2, PR #4-т 4, PR #5-д 2, PR #6-д 2 inline сэтгэгдлийг [review-checklist.md](../review-checklist.md)-ийн
чиглэлээр кодын мөрөн дээр бичсэн. Жагсаалт [README-ийн Review хэсэгт](../README.md#review) бий.

- [PR #3-ын review](https://github.com/Ulmj7/SWE_tandqLab16/pull/3#pullrequestreview-6430303958)
- [PR #4-ийн review](https://github.com/Ulmj7/SWE_tandqLab16/pull/4#pullrequestreview-6430083960)
- [PR #5-ын review](https://github.com/Ulmj7/SWE_tandqLab16/pull/5#pullrequestreview-6430095908)
- [PR #6-гийн review](https://github.com/Ulmj7/SWE_tandqLab16/pull/6#pullrequestreview-6430304111)

## AI-ийн оролцоо

Оюутан EP/BVA тест дизайн, PR #3–#6-гийн review-ийн текст болон README-ийн дүгнэлтийг бичсэн.
PR #3, PR #6-гийн review болон дүгнэлтийн бичвэрийг оюутан AI-ийн тусламжтайгаар өргөтгөсөн.
Cindy тест дизайнаас JUnit тест бичиж, үнийн гурван алдааг засаж, Maven, JaCoCo, PIT-ийг Java 17-оор ажиллуулсан.
Багшийн үнэлгээний дараа Cindy PR #3–#7-г үүсгэж, шууд push-ийн GH013 гаралтыг хадгалсан.
Оюутны review-ийн текстийг PR #3–#6-гийн мөрөн дээр байршуулж, чеклистийн чиглэлийн шошго нэмсэн.
Эхний хэмжилтийн хадгалсан файлуудыг хэвээр ашигласан.
