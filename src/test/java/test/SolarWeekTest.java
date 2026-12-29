package test;

import com.nlf.calendar.SolarMonth;
import com.nlf.calendar.SolarWeek;
import com.nlf.calendar.util.SolarUtil;
import org.junit.Assert;
import org.junit.Test;

/**
 * 阳历周测试
 *
 * @author 6tail
 */
public class SolarWeekTest {

  @Test
  public void test() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 1, 0);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test1() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 7, 0);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test2() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 8, 0);
    Assert.assertEquals(2, week.getIndex());
  }

  @Test
  public void test3() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 1, 1);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test4() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 2, 1);
    Assert.assertEquals(2, week.getIndex());
  }

  @Test
  public void test5() {
    SolarWeek week = SolarWeek.fromYmd(2022, 5, 8, 1);
    Assert.assertEquals(2, week.getIndex());
  }

  @Test
  public void test6() {
    SolarWeek week = SolarWeek.fromYmd(2021, 11, 1, 0);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test7() {
    SolarWeek week = SolarWeek.fromYmd(2021, 11, 1, 1);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test8() {
    SolarWeek week = SolarWeek.fromYmd(2021, 5, 2, 2);
    Assert.assertEquals(1, week.getIndex());
  }

  @Test
  public void test9() {
    SolarWeek week = SolarWeek.fromYmd(2021, 5, 4, 2);
    Assert.assertEquals(2, week.getIndex());
  }

  @Test
  public void test10() {
    SolarWeek week = SolarWeek.fromYmd(2022, 3, 6, 0);
    Assert.assertEquals(11, week.getIndexInYear());
  }

  @Test
  public void test11() {
    SolarWeek week = SolarWeek.fromYmd(2022, 3, 6, 1);
    Assert.assertEquals(10, week.getIndexInYear());
  }

  @Test
  public void test12() {
    java.util.List<SolarWeek> weeks = SolarMonth.fromYm(2022, 7).getWeeks(0);
    SolarWeek last = weeks.get(weeks.size() - 1);
    Assert.assertEquals("2022.7.6", last.toString());
    Assert.assertEquals(1, last.getDaysInMonth().size());
    Assert.assertEquals("2022-07-31", last.getDaysInMonth().get(0).toYmd());
    Assert.assertEquals("2022-08-06", last.getDays().get(6).toYmd());
    for (int start = 0; start < 7; start++) {
      SolarWeek w = SolarWeek.fromYmd(1582, 10, 31, start);
      Assert.assertEquals(SolarUtil.getWeeksOfMonth(1582, 10, start), w.getIndex());
      Assert.assertEquals(w.toString(), SolarWeek.fromYmd(1582, 11, 1, start).next(-1, true).toString());
    }
  }

}
