-- 删除错误的报名记录
DELETE FROM tr_enrollment WHERE id > 13;

-- 删除错误的成绩记录
DELETE FROM tr_record WHERE id > 13;
