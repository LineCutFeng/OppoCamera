package com.coui.appcompat.unitconversionutil;

import android.content.Context;
import com.coui.appcompat.log.COUILog;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.xdo;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$string;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUIUnitConversionUtils {
    private static final boolean COUI_DEBUG;
    private static final double HUNDRED = 100.0d;
    private static final double MILLION = 1000000.0d;
    private static final String NOPOINT = "0";
    private static final String ONEPOINT = "0.0";
    private static final float ONE_MILLION = 1.0E-7f;
    private static final double POINT_NINE_EIGHT = 0.98d;
    private static final String SIXPOINT = "0.00000";
    private static final double SPECIAL = 1024.0d;
    private static final int SQUARE_FIVE = 5;
    private static final int SQUARE_FOUR = 4;
    private static final int SQUARE_THREE = 3;
    private static final String TAG = "COUIUnitConversionUtils";
    private static final double TEN = 10.0d;
    private static final double THOUSAND = 1000.0d;
    private static final String TWOPOINT = "0.00";
    private String mByteShort;
    private String mByteSpeed;
    private Context mContext;
    private String mGigaByteShort;
    private String mGigaByteSpeed;
    private boolean mIfShowNormal;
    private String mKiloByteShort;
    private String mKiloByteSpeed;
    private String mMegaByteShort;
    private String mMegaByteSpeed;
    private String mMoreDownLoad;
    private String mMostDownLoad;
    private String mPetaByteShort;
    private String mPetaByteSpeed;
    private String mSpecialPoint;
    private String mTeraByteShort;
    private String mTeraByteSpeed;

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
    }

    public COUIUnitConversionUtils(Context context) {
        this.mMoreDownLoad = null;
        this.mMostDownLoad = null;
        this.mSpecialPoint = "0.98";
        this.mContext = context;
        this.mIfShowNormal = context.getResources().getBoolean(R$bool.show_direction_normal);
        this.mMoreDownLoad = context.getResources().getString(R$string.more_time_download);
        this.mMostDownLoad = context.getResources().getString(R$string.most_time_download);
        this.mSpecialPoint = formatLocaleNumber(POINT_NINE_EIGHT, TWOPOINT);
        this.mByteShort = this.mContext.getResources().getString(R$string.byteShort);
        this.mKiloByteShort = this.mContext.getResources().getString(R$string.kilobyteShort);
        this.mMegaByteShort = this.mContext.getResources().getString(R$string.megabyteShort);
        this.mGigaByteShort = this.mContext.getResources().getString(R$string.gigabyteShort);
        this.mTeraByteShort = this.mContext.getResources().getString(R$string.terabyteShort);
        this.mPetaByteShort = this.mContext.getResources().getString(R$string.petabyteShort);
        this.mByteSpeed = this.mContext.getResources().getString(R$string.byteSpeed);
        this.mKiloByteSpeed = this.mContext.getResources().getString(R$string.kiloByteSpeed);
        this.mMegaByteSpeed = this.mContext.getResources().getString(R$string.megaByteSpeed);
        this.mGigaByteSpeed = this.mContext.getResources().getString(R$string.gigaByteSpeed);
        this.mTeraByteSpeed = this.mContext.getResources().getString(R$string.teraByteSpeed);
        this.mPetaByteSpeed = this.mContext.getResources().getString(R$string.petaByteSpeed);
    }

    private String formatLocaleNumber(double d, String str) {
        return new DecimalFormat(str, new DecimalFormatSymbols(this.mContext.getResources().getConfiguration().locale)).format(d);
    }

    private String formatNumber(double d, String str, boolean z) {
        DecimalFormat decimalFormat = new DecimalFormat(str, new DecimalFormatSymbols(Locale.CHINA));
        if (!z) {
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        } else {
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        }
        return decimalFormat.format(d);
    }

    private String getChineseDownloadValue(long j) {
        if (0 > j || ((double) j) >= 10000.0d) {
            double d = (double) j;
            if (10000.0d <= d && d < 100000.0d) {
                double doubleValue = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                int i = (int) doubleValue;
                if (doubleValue == ((double) i)) {
                    return i + this.mMoreDownLoad;
                }
                return doubleValue + this.mMoreDownLoad;
            } else if (100000.0d <= d && d < MILLION) {
                double doubleValue2 = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                int i2 = (int) doubleValue2;
                if (doubleValue2 == ((double) i2)) {
                    return i2 + this.mMoreDownLoad;
                }
                return doubleValue2 + this.mMoreDownLoad;
            } else if (MILLION <= d && d < 1.0E7d) {
                double doubleValue3 = Double.valueOf(formatNumber(d / 10000.0d, TWOPOINT, true)).doubleValue();
                return ((int) doubleValue3) + this.mMoreDownLoad;
            } else if (1.0E7d <= d && d < 1.0E8d) {
                double doubleValue4 = Double.valueOf(formatNumber(d / 10000.0d, TWOPOINT, true)).doubleValue();
                return ((int) doubleValue4) + this.mMoreDownLoad;
            } else if (d >= 1.0E8d) {
                double doubleValue5 = Double.valueOf(formatNumber(d / 1.0E8d, SIXPOINT, true)).doubleValue();
                return formatNumber(doubleValue5, ONEPOINT, false) + this.mMostDownLoad;
            } else {
                throw new IllegalArgumentException("the value of the incoming is wrong");
            }
        } else {
            if (j == 0) {
                j++;
            }
            return j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        }
    }

    private String getChineseStripValue(long j) {
        if (0 > j || ((double) j) >= 10000.0d) {
            double d = (double) j;
            if (10000.0d <= d && d < MILLION) {
                double doubleValue = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                int i = (int) doubleValue;
                if (doubleValue == ((double) i)) {
                    return i + this.mMoreDownLoad;
                }
                return doubleValue + this.mMoreDownLoad;
            } else if (MILLION > d || d >= 1.0E8d) {
                throw new IllegalArgumentException("the value of the incoming is wrong");
            } else {
                return formatNumber(d / 10000.0d, "0", true) + this.mMoreDownLoad;
            }
        } else {
            return j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        }
    }

    private String getEnglishDownloadValue(long j) {
        if (0 > j || ((double) j) >= 10000.0d) {
            double d = (double) j;
            if (10000.0d <= d && d < 100000.0d) {
                double doubleValue = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                return ((int) (doubleValue * TEN)) + this.mMoreDownLoad;
            } else if (100000.0d <= d && d < MILLION) {
                double doubleValue2 = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                return ((int) (doubleValue2 * TEN)) + this.mMoreDownLoad;
            } else if (MILLION <= d && d < 1.0E7d) {
                String formatNumber = formatNumber(d / 10000.0d, TWOPOINT, true);
                double doubleValue3 = Double.valueOf(formatNumber).doubleValue() / HUNDRED;
                int i = (int) doubleValue3;
                if (Math.abs(doubleValue3 - ((double) i)) < 1.0000000116860974E-7d) {
                    return i + this.mMostDownLoad;
                }
                return Double.valueOf(formatNumber) + this.mMostDownLoad;
            } else if (1.0E7d <= d && d < 1.0E8d) {
                String formatNumber2 = formatNumber(d / 10000.0d, TWOPOINT, true);
                double doubleValue4 = Double.valueOf(formatNumber2).doubleValue() / HUNDRED;
                int i2 = (int) doubleValue4;
                if (Math.abs(doubleValue4 - ((double) i2)) < 1.0000000116860974E-7d) {
                    return i2 + this.mMostDownLoad;
                }
                return Double.valueOf(formatNumber2) + this.mMostDownLoad;
            } else if (d >= 1.0E8d) {
                double doubleValue5 = Double.valueOf(formatNumber(d / 1.0E8d, SIXPOINT, true)).doubleValue();
                return ((int) (Double.valueOf(formatNumber(doubleValue5, ONEPOINT, false)).doubleValue() * HUNDRED)) + this.mMostDownLoad;
            } else {
                throw new IllegalArgumentException("the value of the incoming is wrong");
            }
        } else {
            if (j == 0) {
                j++;
            }
            return j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        }
    }

    private String getEnglishStripValue(long j) {
        if (0 > j || ((double) j) >= 10000.0d) {
            double d = (double) j;
            if (10000.0d <= d && d < MILLION) {
                double doubleValue = Double.valueOf(formatNumber(d / 10000.0d, ONEPOINT, true)).doubleValue();
                return ((int) (doubleValue * TEN)) + this.mMoreDownLoad;
            } else if (MILLION > d || d >= 1.0E8d) {
                throw new IllegalArgumentException("the value of the incoming is wrong");
            } else {
                return ((int) (Double.valueOf(formatNumber(d / 10000.0d, "0", true)).doubleValue() * TEN)) + this.mMoreDownLoad;
            }
        } else {
            return j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        }
    }

    private String getStringComposite(String str, String str2) {
        if (COUI_DEBUG) {
            al2.a(xdo.a("getStringComposite content:", str, ",unit:", str, ",mIfShowNormal:"), this.mIfShowNormal, TAG);
        }
        if (this.mIfShowNormal) {
            return eq.a(str, str2);
        }
        return fq.a(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str);
    }

    private boolean isChinese() {
        String country = this.mContext.getResources().getConfiguration().locale.getCountry();
        if (country == null) {
            return false;
        }
        if (country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK")) {
            return true;
        }
        return false;
    }

    public String getDownLoadValue(long j) {
        if (isChinese()) {
            return getChineseDownloadValue(j);
        }
        return getEnglishDownloadValue(j);
    }

    public String getSpeedValue(long j) {
        if (0 <= j) {
            double d = (double) j;
            if (d < THOUSAND) {
                String formatNumber = formatNumber(d, "0", true);
                long parseLong = Long.parseLong(formatNumber);
                String formatLocaleNumber = formatLocaleNumber(Double.valueOf(formatNumber).doubleValue(), "0");
                double d2 = (double) parseLong;
                if (THOUSAND <= d2 && d2 < SPECIAL) {
                    return getUnitValue(parseLong);
                }
                StringBuilder a2 = wdo.a(formatLocaleNumber);
                a2.append(this.mByteSpeed);
                return a2.toString();
            }
        }
        double d3 = (double) j;
        if (THOUSAND <= d3 && d3 < 1024000.0d) {
            String formatNumber2 = formatNumber(d3 / SPECIAL, "0", true);
            long parseLong2 = Long.parseLong(formatNumber2) * 1024;
            String formatLocaleNumber2 = formatLocaleNumber(Double.valueOf(formatNumber2).doubleValue(), "0");
            double d4 = (double) parseLong2;
            if (1024000.0d <= d4 && d4 < Math.pow(SPECIAL, 2.0d) * HUNDRED) {
                return getUnitValue(parseLong2);
            }
            StringBuilder a3 = wdo.a(formatLocaleNumber2);
            a3.append(this.mKiloByteSpeed);
            return a3.toString();
        } else if (1024000.0d <= d3 && d3 < Math.pow(SPECIAL, 2.0d) * HUNDRED) {
            String formatNumber3 = formatNumber(d3 / Math.pow(SPECIAL, 2.0d), ONEPOINT, true);
            long pow = (long) (Math.pow(SPECIAL, 2.0d) * Double.valueOf(formatNumber3).doubleValue());
            String formatLocaleNumber3 = formatLocaleNumber(Double.valueOf(formatNumber3).doubleValue(), ONEPOINT);
            double d5 = (double) pow;
            if (Math.pow(SPECIAL, 2.0d) * HUNDRED <= d5 && d5 < Math.pow(SPECIAL, 2.0d) * THOUSAND) {
                return getUnitValue(pow);
            }
            StringBuilder a4 = wdo.a(formatLocaleNumber3);
            a4.append(this.mMegaByteSpeed);
            return a4.toString();
        } else if (Math.pow(SPECIAL, 2.0d) * HUNDRED <= d3 && d3 < Math.pow(SPECIAL, 2.0d) * THOUSAND) {
            String formatNumber4 = formatNumber(d3 / Math.pow(SPECIAL, 2.0d), "0", true);
            long pow2 = (long) (Math.pow(SPECIAL, 2.0d) * Double.valueOf(formatNumber4).doubleValue());
            String formatLocaleNumber4 = formatLocaleNumber(Double.valueOf(formatNumber4).doubleValue(), "0");
            double d6 = (double) pow2;
            if (Math.pow(SPECIAL, 2.0d) * THOUSAND <= d6 && d6 < Math.pow(SPECIAL, 3.0d)) {
                return getUnitValue(pow2);
            }
            StringBuilder a5 = wdo.a(formatLocaleNumber4);
            a5.append(this.mMegaByteSpeed);
            return a5.toString();
        } else if (Math.pow(SPECIAL, 2.0d) * THOUSAND > d3 || d3 >= Math.pow(SPECIAL, 3.0d)) {
            if (Math.pow(SPECIAL, 3.0d) <= d3 && d3 < Math.pow(SPECIAL, 3.0d) * TEN) {
                String formatNumber5 = formatNumber(d3 / Math.pow(SPECIAL, 3.0d), TWOPOINT, true);
                long pow3 = (long) (Math.pow(SPECIAL, 3.0d) * Double.valueOf(formatNumber5).doubleValue());
                String formatLocaleNumber5 = formatLocaleNumber(Double.valueOf(formatNumber5).doubleValue(), TWOPOINT);
                double d7 = (double) pow3;
                if (Math.pow(SPECIAL, 3.0d) * TEN <= d7 && d7 < Math.pow(SPECIAL, 3.0d) * HUNDRED) {
                    return getUnitValue(pow3);
                }
                StringBuilder a6 = wdo.a(formatLocaleNumber5);
                a6.append(this.mGigaByteSpeed);
                return a6.toString();
            } else if (Math.pow(SPECIAL, 3.0d) * TEN <= d3 && d3 < Math.pow(SPECIAL, 3.0d) * HUNDRED) {
                String formatNumber6 = formatNumber(d3 / Math.pow(SPECIAL, 3.0d), ONEPOINT, true);
                long pow4 = (long) (Math.pow(SPECIAL, 3.0d) * Double.valueOf(formatNumber6).doubleValue());
                String formatLocaleNumber6 = formatLocaleNumber(Double.valueOf(formatNumber6).doubleValue(), ONEPOINT);
                double d8 = (double) pow4;
                if (Math.pow(SPECIAL, 3.0d) * HUNDRED <= d8 && d8 < Math.pow(SPECIAL, 3.0d) * THOUSAND) {
                    return getUnitValue(pow4);
                }
                StringBuilder a7 = wdo.a(formatLocaleNumber6);
                a7.append(this.mGigaByteSpeed);
                return a7.toString();
            } else if (Math.pow(SPECIAL, 3.0d) * HUNDRED <= d3 && d3 < Math.pow(SPECIAL, 3.0d) * THOUSAND) {
                String formatNumber7 = formatNumber(d3 / Math.pow(SPECIAL, 3.0d), "0", true);
                long pow5 = (long) (Math.pow(SPECIAL, 3.0d) * Double.valueOf(formatNumber7).doubleValue());
                String formatLocaleNumber7 = formatLocaleNumber(Double.valueOf(formatNumber7).doubleValue(), "0");
                double d9 = (double) pow5;
                if (Math.pow(SPECIAL, 3.0d) * THOUSAND <= d9 && d9 < Math.pow(SPECIAL, 4.0d)) {
                    return getUnitValue(pow5);
                }
                StringBuilder a8 = wdo.a(formatLocaleNumber7);
                a8.append(this.mGigaByteSpeed);
                return a8.toString();
            } else if (Math.pow(SPECIAL, 3.0d) * THOUSAND > d3 || d3 >= Math.pow(SPECIAL, 4.0d)) {
                if (Math.pow(SPECIAL, 4.0d) <= d3 && d3 < Math.pow(SPECIAL, 4.0d) * TEN) {
                    String formatNumber8 = formatNumber(d3 / Math.pow(SPECIAL, 4.0d), TWOPOINT, true);
                    long pow6 = (long) (Math.pow(SPECIAL, 4.0d) * Double.valueOf(formatNumber8).doubleValue());
                    String formatLocaleNumber8 = formatLocaleNumber(Double.valueOf(formatNumber8).doubleValue(), TWOPOINT);
                    double d10 = (double) pow6;
                    if (Math.pow(SPECIAL, 4.0d) * TEN <= d10 && d10 < Math.pow(SPECIAL, 4.0d) * HUNDRED) {
                        return getUnitValue(pow6);
                    }
                    StringBuilder a9 = wdo.a(formatLocaleNumber8);
                    a9.append(this.mTeraByteSpeed);
                    return a9.toString();
                } else if (Math.pow(SPECIAL, 4.0d) * TEN <= d3 && d3 < Math.pow(SPECIAL, 4.0d) * HUNDRED) {
                    String formatNumber9 = formatNumber(d3 / Math.pow(SPECIAL, 4.0d), ONEPOINT, true);
                    long pow7 = (long) (Math.pow(SPECIAL, 4.0d) * Double.valueOf(formatNumber9).doubleValue());
                    String formatLocaleNumber9 = formatLocaleNumber(Double.valueOf(formatNumber9).doubleValue(), ONEPOINT);
                    double d11 = (double) pow7;
                    if (Math.pow(SPECIAL, 4.0d) * HUNDRED <= d11 && d11 < Math.pow(SPECIAL, 4.0d) * THOUSAND) {
                        return getUnitValue(pow7);
                    }
                    StringBuilder a10 = wdo.a(formatLocaleNumber9);
                    a10.append(this.mTeraByteSpeed);
                    return a10.toString();
                } else if (Math.pow(SPECIAL, 4.0d) * HUNDRED <= d3 && d3 < Math.pow(SPECIAL, 4.0d) * THOUSAND) {
                    String formatNumber10 = formatNumber(d3 / Math.pow(SPECIAL, 4.0d), "0", true);
                    long pow8 = (long) (Math.pow(SPECIAL, 4.0d) * Double.valueOf(formatNumber10).doubleValue());
                    double d12 = (double) pow8;
                    if (Math.pow(SPECIAL, 4.0d) * THOUSAND <= d12 && d12 < Math.pow(SPECIAL, 5.0d)) {
                        return getUnitValue(pow8);
                    }
                    StringBuilder a11 = wdo.a(formatNumber10);
                    a11.append(this.mTeraByteSpeed);
                    return a11.toString();
                } else if (Math.pow(SPECIAL, 4.0d) * THOUSAND > d3 || d3 >= Math.pow(SPECIAL, 5.0d)) {
                    if (Math.pow(SPECIAL, 5.0d) <= d3 && d3 < Math.pow(SPECIAL, 5.0d) * TEN) {
                        String formatNumber11 = formatNumber(d3 / Math.pow(SPECIAL, 5.0d), TWOPOINT, true);
                        long pow9 = (long) (Math.pow(SPECIAL, 5.0d) * Double.valueOf(formatNumber11).doubleValue());
                        String formatLocaleNumber10 = formatLocaleNumber(Double.valueOf(formatNumber11).doubleValue(), TWOPOINT);
                        double d13 = (double) pow9;
                        if (Math.pow(SPECIAL, 5.0d) * TEN <= d13 && d13 < Math.pow(SPECIAL, 5.0d) * HUNDRED) {
                            return getUnitValue(pow9);
                        }
                        StringBuilder a12 = wdo.a(formatLocaleNumber10);
                        a12.append(this.mPetaByteSpeed);
                        return a12.toString();
                    } else if (Math.pow(SPECIAL, 5.0d) * TEN <= d3 && d3 < Math.pow(SPECIAL, 5.0d) * HUNDRED) {
                        String formatNumber12 = formatNumber(d3 / Math.pow(SPECIAL, 5.0d), ONEPOINT, true);
                        long pow10 = (long) (Math.pow(SPECIAL, 5.0d) * Double.valueOf(formatNumber12).doubleValue());
                        String formatLocaleNumber11 = formatLocaleNumber(Double.valueOf(formatNumber12).doubleValue(), ONEPOINT);
                        double d14 = (double) pow10;
                        if (Math.pow(SPECIAL, 5.0d) * HUNDRED <= d14 && d14 < Math.pow(SPECIAL, 5.0d) * THOUSAND) {
                            return getUnitValue(pow10);
                        }
                        StringBuilder a13 = wdo.a(formatLocaleNumber11);
                        a13.append(this.mPetaByteSpeed);
                        return a13.toString();
                    } else if (Math.pow(SPECIAL, 5.0d) * HUNDRED > d3 || d3 >= Math.pow(SPECIAL, 5.0d) * THOUSAND) {
                        throw new IllegalArgumentException("the value of the incoming is wrong");
                    } else {
                        return formatLocaleNumber(d3 / Math.pow(SPECIAL, 5.0d), "0") + this.mPetaByteSpeed;
                    }
                } else if (d3 > Math.pow(SPECIAL, 4.0d) * 1023.0d) {
                    return getUnitValue((long) Math.pow(SPECIAL, 5.0d));
                } else {
                    return this.mSpecialPoint + this.mPetaByteSpeed;
                }
            } else if (d3 > Math.pow(SPECIAL, 3.0d) * 1023.0d) {
                return getUnitValue((long) Math.pow(SPECIAL, 4.0d));
            } else {
                return this.mSpecialPoint + this.mTeraByteSpeed;
            }
        } else if (d3 > Math.pow(SPECIAL, 2.0d) * 1023.0d) {
            return getUnitValue((long) Math.pow(SPECIAL, 3.0d));
        } else {
            return this.mSpecialPoint + this.mGigaByteSpeed;
        }
    }

    public String getStripValue(long j) {
        if (isChinese()) {
            return getChineseStripValue(j);
        }
        return getEnglishStripValue(j);
    }

    public String getTransformUnitValue(long j, double d) {
        double d2;
        if (0 <= j) {
            double d3 = (double) j;
            if (d3 < THOUSAND) {
                String formatNumber = formatNumber(d3, "0", true);
                long parseLong = Long.parseLong(formatNumber);
                String formatLocaleNumber = formatLocaleNumber(Double.valueOf(formatNumber).doubleValue(), "0");
                double d4 = (double) parseLong;
                if (THOUSAND > d4 || d4 >= SPECIAL) {
                    return getStringComposite(formatLocaleNumber, this.mByteShort);
                }
                return getUnitValue(parseLong);
            }
        }
        double d5 = (double) j;
        if (THOUSAND <= d5 && d5 < 1024000.0d) {
            String formatNumber2 = formatNumber(d5 / d, "0", true);
            long parseLong2 = Long.parseLong(formatNumber2) * ((long) d);
            String formatLocaleNumber2 = formatLocaleNumber(Double.valueOf(formatNumber2).doubleValue(), "0");
            double d6 = (double) parseLong2;
            if (1024000.0d > d6 || d6 >= Math.pow(SPECIAL, 2.0d) * HUNDRED) {
                return getStringComposite(formatLocaleNumber2, this.mKiloByteShort);
            }
            return getTransformUnitValue(parseLong2, d);
        } else if (1024000.0d > d5 || d5 >= Math.pow(SPECIAL, 2.0d) * HUNDRED) {
            double d7 = SPECIAL;
            if (Math.pow(SPECIAL, 2.0d) * HUNDRED <= d5) {
                if (d5 < Math.pow(SPECIAL, 2.0d) * THOUSAND) {
                    String formatNumber3 = formatNumber(d5 / Math.pow(d, 2.0d), "0", true);
                    long pow = (long) (Math.pow(d, 2.0d) * Double.valueOf(formatNumber3).doubleValue());
                    String formatLocaleNumber3 = formatLocaleNumber(Double.valueOf(formatNumber3).doubleValue(), "0");
                    double d8 = (double) pow;
                    if (Math.pow(SPECIAL, 2.0d) * THOUSAND > d8 || d8 >= Math.pow(SPECIAL, 3.0d)) {
                        return getStringComposite(formatLocaleNumber3, this.mMegaByteShort);
                    }
                    return getTransformUnitValue(pow, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 2.0d) * THOUSAND <= d5) {
                if (d5 >= Math.pow(d7, 3.0d)) {
                    d7 = SPECIAL;
                } else if (d == THOUSAND) {
                    String formatNumber4 = formatNumber(d5 / Math.pow(d, 3.0d), TWOPOINT, true);
                    Double.valueOf(formatNumber4).doubleValue();
                    Math.pow(d, 3.0d);
                    return getStringComposite(formatLocaleNumber(Double.valueOf(formatNumber4).doubleValue(), TWOPOINT), this.mGigaByteShort);
                } else {
                    if (d == SPECIAL) {
                        if (d5 > Math.pow(SPECIAL, 2.0d) * 1023.0d) {
                            return getUnitValue((long) Math.pow(SPECIAL, 3.0d));
                        }
                        return getStringComposite(this.mSpecialPoint, this.mGigaByteShort);
                    }
                    return null;
                }
            }
            if (Math.pow(d7, 3.0d) <= d5) {
                if (d5 < Math.pow(d7, 3.0d) * TEN) {
                    String formatNumber5 = formatNumber(d5 / Math.pow(d, 3.0d), TWOPOINT, true);
                    long pow2 = (long) (Math.pow(d, 3.0d) * Double.valueOf(formatNumber5).doubleValue());
                    String formatLocaleNumber4 = formatLocaleNumber(Double.valueOf(formatNumber5).doubleValue(), TWOPOINT);
                    double d9 = (double) pow2;
                    if (Math.pow(SPECIAL, 3.0d) * TEN > d9 || d9 >= Math.pow(SPECIAL, 3.0d) * HUNDRED) {
                        return getStringComposite(formatLocaleNumber4, this.mGigaByteShort);
                    }
                    return getTransformUnitValue(pow2, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 3.0d) * TEN <= d5) {
                if (d5 < Math.pow(d7, 3.0d) * HUNDRED) {
                    String formatNumber6 = formatNumber(d5 / Math.pow(d, 3.0d), ONEPOINT, true);
                    long pow3 = (long) (Math.pow(d, 3.0d) * Double.valueOf(formatNumber6).doubleValue());
                    String formatLocaleNumber5 = formatLocaleNumber(Double.valueOf(formatNumber6).doubleValue(), ONEPOINT);
                    double d10 = (double) pow3;
                    if (Math.pow(SPECIAL, 3.0d) * HUNDRED > d10 || d10 >= Math.pow(SPECIAL, 3.0d) * THOUSAND) {
                        return getStringComposite(formatLocaleNumber5, this.mGigaByteShort);
                    }
                    return getTransformUnitValue(pow3, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 3.0d) * HUNDRED <= d5) {
                if (d5 < Math.pow(d7, 3.0d) * THOUSAND) {
                    String formatNumber7 = formatNumber(d5 / Math.pow(d, 3.0d), "0", true);
                    long pow4 = (long) (Math.pow(d, 3.0d) * Double.valueOf(formatNumber7).doubleValue());
                    String formatLocaleNumber6 = formatLocaleNumber(Double.valueOf(formatNumber7).doubleValue(), "0");
                    double d11 = (double) pow4;
                    if (Math.pow(SPECIAL, 3.0d) * THOUSAND > d11 || d11 >= Math.pow(SPECIAL, 4.0d)) {
                        return getStringComposite(formatLocaleNumber6, this.mGigaByteShort);
                    }
                    return getTransformUnitValue(pow4, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 3.0d) * THOUSAND <= d5) {
                if (d5 >= Math.pow(d7, 4.0d)) {
                    d7 = SPECIAL;
                } else if (d == THOUSAND) {
                    String formatNumber8 = formatNumber(d5 / Math.pow(d, 4.0d), TWOPOINT, true);
                    Double.valueOf(formatNumber8).doubleValue();
                    Math.pow(d, 4.0d);
                    return getStringComposite(formatLocaleNumber(Double.valueOf(formatNumber8).doubleValue(), TWOPOINT), this.mTeraByteShort);
                } else {
                    if (d == SPECIAL) {
                        if (d5 > Math.pow(SPECIAL, 3.0d) * 1023.0d) {
                            return getUnitValue((long) Math.pow(SPECIAL, 4.0d));
                        }
                        return getStringComposite(this.mSpecialPoint, this.mTeraByteShort);
                    }
                    return null;
                }
            }
            if (Math.pow(d7, 4.0d) <= d5) {
                if (d5 < Math.pow(d7, 4.0d) * TEN) {
                    String formatNumber9 = formatNumber(d5 / Math.pow(d, 4.0d), TWOPOINT, true);
                    long pow5 = (long) (Math.pow(d, 4.0d) * Double.valueOf(formatNumber9).doubleValue());
                    String formatLocaleNumber7 = formatLocaleNumber(Double.valueOf(formatNumber9).doubleValue(), TWOPOINT);
                    double d12 = (double) pow5;
                    if (Math.pow(SPECIAL, 4.0d) * TEN > d12 || d12 >= Math.pow(SPECIAL, 4.0d) * HUNDRED) {
                        return getStringComposite(formatLocaleNumber7, this.mTeraByteShort);
                    }
                    return getTransformUnitValue(pow5, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 4.0d) * TEN <= d5) {
                if (d5 < Math.pow(d7, 4.0d) * HUNDRED) {
                    String formatNumber10 = formatNumber(d5 / Math.pow(d, 4.0d), ONEPOINT, true);
                    long pow6 = (long) (Math.pow(d, 4.0d) * Double.valueOf(formatNumber10).doubleValue());
                    String formatLocaleNumber8 = formatLocaleNumber(Double.valueOf(formatNumber10).doubleValue(), ONEPOINT);
                    double d13 = (double) pow6;
                    if (Math.pow(SPECIAL, 4.0d) * HUNDRED > d13 || d13 >= Math.pow(SPECIAL, 4.0d) * THOUSAND) {
                        return getStringComposite(formatLocaleNumber8, this.mTeraByteShort);
                    }
                    return getTransformUnitValue(pow6, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 4.0d) * HUNDRED <= d5) {
                if (d5 < Math.pow(d7, 4.0d) * THOUSAND) {
                    String formatNumber11 = formatNumber(d5 / Math.pow(d, 4.0d), "0", true);
                    long pow7 = (long) (Math.pow(d, 4.0d) * Double.valueOf(formatNumber11).doubleValue());
                    String formatLocaleNumber9 = formatLocaleNumber(Double.valueOf(formatNumber11).doubleValue(), "0");
                    double d14 = (double) pow7;
                    if (Math.pow(SPECIAL, 4.0d) * THOUSAND > d14 || d14 >= Math.pow(SPECIAL, 5.0d)) {
                        return getStringComposite(formatLocaleNumber9, this.mTeraByteShort);
                    }
                    return getTransformUnitValue(pow7, d);
                }
                d7 = SPECIAL;
            }
            if (Math.pow(d7, 4.0d) * THOUSAND > d5) {
                d2 = d7;
            } else if (d5 >= Math.pow(d7, 5.0d)) {
                d2 = SPECIAL;
            } else if (d == THOUSAND) {
                String formatNumber12 = formatNumber(d5 / Math.pow(d, 5.0d), TWOPOINT, true);
                Double.valueOf(formatNumber12).doubleValue();
                Math.pow(d, 5.0d);
                return getStringComposite(formatLocaleNumber(Double.valueOf(formatNumber12).doubleValue(), TWOPOINT), this.mPetaByteShort);
            } else {
                if (d == SPECIAL) {
                    if (d5 > Math.pow(SPECIAL, 4.0d) * 1023.0d) {
                        return getUnitValue((long) Math.pow(SPECIAL, 5.0d));
                    }
                    return getStringComposite(this.mSpecialPoint, this.mPetaByteShort);
                }
                return null;
            }
            if (Math.pow(d2, 5.0d) <= d5 && d5 < Math.pow(d2, 5.0d) * TEN) {
                String formatNumber13 = formatNumber(d5 / Math.pow(d2, 5.0d), TWOPOINT, true);
                long pow8 = (long) (Math.pow(d2, 5.0d) * Double.valueOf(formatNumber13).doubleValue());
                String formatLocaleNumber10 = formatLocaleNumber(Double.valueOf(formatNumber13).doubleValue(), TWOPOINT);
                double d15 = (double) pow8;
                if (Math.pow(d2, 5.0d) * TEN > d15 || d15 >= Math.pow(d2, 5.0d) * HUNDRED) {
                    return getStringComposite(formatLocaleNumber10, this.mPetaByteShort);
                }
                return getUnitValue(pow8);
            } else if (Math.pow(d2, 5.0d) * TEN <= d5 && d5 < Math.pow(d2, 5.0d) * HUNDRED) {
                String formatNumber14 = formatNumber(d5 / Math.pow(d2, 5.0d), ONEPOINT, true);
                long pow9 = (long) (Math.pow(d2, 5.0d) * Double.valueOf(formatNumber14).doubleValue());
                String formatLocaleNumber11 = formatLocaleNumber(Double.valueOf(formatNumber14).doubleValue(), ONEPOINT);
                double d16 = (double) pow9;
                if (Math.pow(d2, 5.0d) * HUNDRED > d16 || d16 >= Math.pow(d2, 5.0d) * THOUSAND) {
                    return getStringComposite(formatLocaleNumber11, this.mPetaByteShort);
                }
                return getUnitValue(pow9);
            } else if (Math.pow(d2, 5.0d) * HUNDRED > d5 || d5 >= Math.pow(d2, 5.0d) * THOUSAND) {
                throw new IllegalArgumentException("the value of the incoming is wrong");
            } else {
                return formatLocaleNumber(d5 / Math.pow(d2, 5.0d), "0") + this.mPetaByteShort;
            }
        } else {
            String formatNumber15 = formatNumber(d5 / Math.pow(d, 2.0d), ONEPOINT, true);
            long pow10 = (long) (Math.pow(d, 2.0d) * Double.valueOf(formatNumber15).doubleValue());
            String formatLocaleNumber12 = formatLocaleNumber(Double.valueOf(formatNumber15).doubleValue(), ONEPOINT);
            double d17 = (double) pow10;
            if (Math.pow(SPECIAL, 2.0d) * HUNDRED > d17 || d17 >= Math.pow(SPECIAL, 2.0d) * THOUSAND) {
                return getStringComposite(formatLocaleNumber12, this.mMegaByteShort);
            }
            return getTransformUnitValue(pow10, d);
        }
    }

    public String getUnitThousandValue(long j) {
        return getTransformUnitValue(j, THOUSAND);
    }

    public String getUnitValue(long j) {
        return getTransformUnitValue(j, SPECIAL);
    }

    public String getDownLoadValue(long j, Locale locale) {
        String country = locale != null ? locale.getCountry() : null;
        if (country != null && (country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK"))) {
            return getChineseDownloadValue(j);
        }
        if (country != null) {
            return getEnglishDownloadValue(j);
        }
        return null;
    }

    public String getStripValue(long j, Locale locale) {
        String country = locale != null ? locale.getCountry() : null;
        if (country != null && (country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK"))) {
            return getChineseStripValue(j);
        }
        if (country != null) {
            return getEnglishStripValue(j);
        }
        return null;
    }
}
