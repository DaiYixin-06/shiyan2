package org.example;

import org.apache.log4j.Logger;

/**
 * 演示程序：统计一组成绩的平均分与最高分。
 * 日志由 log4j 输出，MySQL 驱动由 Maven 依赖自动加入 classpath。
 */
public class App {

    private static final Logger LOGGER = Logger.getLogger(App.class);

    /** 求平均分 */
    public static double average(int[] scores) {
        if (scores == null || scores.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return (double) sum / scores.length;
    }

    /** 求最高分 */
    public static int max(int[] scores) {
        int m = scores[0];
        for (int s : scores) {
            if (s > m) {
                m = s;
            }
        }
        return m;
    }

    /** 求最低分 */
    public static int min(int[] scores) {
        int m = scores[0];
        for (int s : scores) {
            if (s < m) {
                m = s;
            }
        }
        return m;
    }

    /** 按分数返回成绩等级（合作者新增） */
    public static String getLevel(int score) {
        if (score >= 90) {
            return "优秀";
        } else if (score >= 80) {
            return "良好";
        } else if (score >= 60) {
            return "及格";
        }
        return "不及格";
    }

    public static void main(String[] args) {
        int[] scores = {88, 92, 79, 95, 61};

        LOGGER.info("程序启动，成绩条数：" + scores.length);
        System.out.println("成绩：" + java.util.Arrays.toString(scores));
        System.out.printf("平均分：%.1f%n", average(scores));
        System.out.println("最高分：" + max(scores));
        System.out.println("最低分：" + min(scores));

        // 验证 Maven 依赖已经进入 classpath
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            LOGGER.info("MySQL 驱动已由 Maven 导入 classpath");
            System.out.println("MySQL 驱动：已加载");
        } catch (ClassNotFoundException e) {
            LOGGER.error("MySQL 驱动未找到", e);
            System.out.println("MySQL 驱动：未找到");
        }
    }
}
