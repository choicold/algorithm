-- 테이블: FOOD_PRODUCT
-- 요구사항: 식품 분류 별로 가격이 제일 비싼 식품의 (분류 가격 이름), "과자/국/김치/식용유" 인 경우만 출력, 식품 가격 기준 내림차순
SELECT CATEGORY, PRICE, PRODUCT_NAME
FROM FOOD_PRODUCT
WHERE (CATEGORY, PRICE) IN (
    SELECT CATEGORY, MAX(PRICE)
    FROM FOOD_PRODUCT
    WHERE CATEGORY IN ('과자', '국', '김치', '식용유')
    GROUP BY CATEGORY
)
ORDER BY PRICE DESC