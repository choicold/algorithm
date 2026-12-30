-- 이름이 없는 채로 들어온 동물의 id를 조회하는 sql 이때 id는 오름차순 정렬
SELECT ANIMAL_ID
FROM ANIMAL_INS
WHERE NAME is NULL
ORDER BY ANIMAL_ID