-- 동물 보호소에 들어온 동물 중 아픈 동물의 아이디와 이름을 조회
SELECT ai.ANIMAL_ID, ai.NAME
FROM ANIMAL_INS AS ai
WHERE ai.INTAKE_CONDITION = "Sick"