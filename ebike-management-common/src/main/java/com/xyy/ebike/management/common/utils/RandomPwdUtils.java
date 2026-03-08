package com.xyy.ebike.management.common.utils;

import java.util.Random;

/**
 * 生成随机密码：复杂9位
 * nextIndex随机生成一个未赋值的位置，程序先随机生成4个不同类型的字符，放到随机位置上，然后给未赋值的其他位置随机生成字符。
 */
public class RandomPwdUtils {

  private static final String SPECIAL_CHARS = "1234567890";

  private static int nextIndex(char[] chars, Random rnd) {
    int index = rnd.nextInt(chars.length);
    while (chars[index] != 0) {
      index = rnd.nextInt(chars.length);
    }
    return index;
  }

  private static char nextSpecialChar(Random rnd) {
    return SPECIAL_CHARS.charAt(rnd.nextInt(SPECIAL_CHARS.length()));
  }

  private static char nextUpperlLetter(Random rnd) {
    return (char) ('A' + rnd.nextInt(26));
  }

  private static char nextLowerLetter(Random rnd) {
    return (char) ('a' + rnd.nextInt(26));
  }

  private static char nextNumLetter(Random rnd) {
    return (char) ('0' + rnd.nextInt(10));
  }

  private static char nextChar(Random rnd) {
    switch (rnd.nextInt(3)) {
      case 0:
        return (char) ('a' + rnd.nextInt(26));
      case 1:
        return (char) ('A' + rnd.nextInt(26));
      case 2:
        return (char) ('0' + rnd.nextInt(10));
      default:
        return SPECIAL_CHARS.charAt(rnd.nextInt(SPECIAL_CHARS.length()));
    }
  }

  /**
   * 生成随机密码：复杂9位
   *
   * @return 密码字符串
   */
  public static String randomPassword(int length) {
    char[] chars = new char[length];
    Random rnd = new Random();
    chars[nextIndex(chars, rnd)] = nextSpecialChar(rnd);
    chars[nextIndex(chars, rnd)] = nextUpperlLetter(rnd);
    chars[nextIndex(chars, rnd)] = nextLowerLetter(rnd);
    chars[nextIndex(chars, rnd)] = nextNumLetter(rnd);
    for (int i = 0; i < length; i++) {
      if (chars[i] == 0) {
        chars[i] = nextChar(rnd);
      }
    }
    return new String(chars);
  }

  public static void main(String[] args) {
    System.out.println(randomPassword(9));
  }
}

