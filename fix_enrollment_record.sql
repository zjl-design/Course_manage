-- 修复报名记录的course_id
UPDATE tr_enrollment SET course_id = 2015075201010671624 WHERE id IN (33, 34, 35, 36);
UPDATE tr_enrollment SET course_id = 2015075201010671625 WHERE id IN (30, 31, 32);
UPDATE tr_enrollment SET course_id = 2015075201010671626 WHERE id IN (25, 26, 27, 28);
UPDATE tr_enrollment SET course_id = 2015075201010671627 WHERE id IN (22, 23, 24, 29);
UPDATE tr_enrollment SET course_id = 2015075201010671628 WHERE id IN (20, 21);
UPDATE tr_enrollment SET course_id = 2015075201010671630 WHERE id IN (17, 18, 19);
UPDATE tr_enrollment SET course_id = 2015075201010671631 WHERE id IN (14, 15, 16);

-- 修复成绩记录的course_id
UPDATE tr_record SET course_id = 2015075201010671624 WHERE id IN (4, 5, 6, 7);
UPDATE tr_record SET course_id = 2015075201010671625 WHERE id IN (8, 9, 10);
UPDATE tr_record SET course_id = 2015075201010671626 WHERE id IN (11, 12, 13);
UPDATE tr_record SET course_id = 2015075201010671631 WHERE id IN (14, 15);
