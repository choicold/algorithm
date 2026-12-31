-- 테이블: CAR_RENTAL_COMPANY_RENTAL_HISTORY
-- 요구사항: 2022년 10월 16일에 대여 중인 자동차의 경우 '대여중'/대여 중이지 않은 자동차의 경우 대여 가능을 표시하는 AVAILABILITY을 추가 자동차 ID와 리스트를 출력
SELECT CAR_ID, 
    CASE 
        WHEN CAR_ID IN (
            SELECT CAR_ID
            FROM CAR_RENTAL_COMPANY_RENTAL_HISTORY
            WHERE START_DATE <= '2022-10-16' AND END_DATE >= '2022-10-16'
        ) THEN '대여중' 
        ELSE '대여 가능'
    END AVAILABILITY
FROM CAR_RENTAL_COMPANY_RENTAL_HISTORY
GROUP BY CAR_ID
ORDER BY CAR_ID DESC