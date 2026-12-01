select class
from courses
GROUP BY class
HAVING COUNT(student)>=5;