package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.meicam.sdk.NvsFxDescription;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: XmlFileParser.kt */
@SourceDebugExtension({"SMAP\nXmlFileParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmlFileParser.kt\ncom/oplus/gallery/framework/abilities/config/parser/XmlFileParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
/* loaded from: classes9.dex */
public final class y6o implements j7a {
    public static String b;

    /* renamed from: a  reason: collision with root package name */
    public final Context f12435a;

    public y6o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12435a = context;
    }

    @VisibleForTesting(otherwise = 2)
    public static String b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "xml");
        try {
            Result.Companion companion = Result.Companion;
            InputStreamReader inputStreamReader = new InputStreamReader(context.getAssets().open(str), StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    String sb2 = sb.toString();
                    CloseableKt.closeFinally(bufferedReader, null);
                    CloseableKt.closeFinally(inputStreamReader, null);
                    return sb2;
                }
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.o("XmlFileParser", "getDefaultXmlFromAssets failure", c);
            }
            return null;
        }
    }

    public static lte c(String str) {
        Object obj;
        if (TextUtils.isEmpty(str)) {
            kg8.K("XmlFileParser", "parseConfigValueFromXml, xml is empty.", null);
            return new lte("xml is empty", null, false);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(new StringReader(str));
            newPullParser.nextTag();
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (2 == eventType) {
                    String name = newPullParser.getName();
                    if (!TextUtils.isEmpty(name) && !name.equals("config") && !name.equals("version")) {
                        String attributeValue = newPullParser.getAttributeValue(0);
                        Locale locale = Locale.ROOT;
                        String lowerCase = "INTEGER".toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(attributeValue, lowerCase)) {
                            Intrinsics.checkNotNull(name);
                            String nextText = newPullParser.nextText();
                            Intrinsics.checkNotNullExpressionValue(nextText, "nextText(...)");
                            linkedHashMap.put(name, Integer.valueOf(Integer.parseInt(nextText)));
                        } else {
                            String lowerCase2 = "LONG".toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (Intrinsics.areEqual(attributeValue, lowerCase2)) {
                                Intrinsics.checkNotNull(name);
                                String nextText2 = newPullParser.nextText();
                                Intrinsics.checkNotNullExpressionValue(nextText2, "nextText(...)");
                                linkedHashMap.put(name, Long.valueOf(Long.parseLong(nextText2)));
                            } else {
                                String lowerCase3 = NvsFxDescription.ParamInfoObject.PARAM_TYPE_FLOAT.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                if (Intrinsics.areEqual(attributeValue, lowerCase3)) {
                                    Intrinsics.checkNotNull(name);
                                    String nextText3 = newPullParser.nextText();
                                    Intrinsics.checkNotNullExpressionValue(nextText3, "nextText(...)");
                                    linkedHashMap.put(name, Float.valueOf(Float.parseFloat(nextText3)));
                                } else {
                                    String lowerCase4 = "BOOLEAN".toLowerCase(locale);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                    if (Intrinsics.areEqual(attributeValue, lowerCase4)) {
                                        Intrinsics.checkNotNull(name);
                                        linkedHashMap.put(name, Boolean.valueOf(Boolean.parseBoolean(newPullParser.nextText())));
                                    } else {
                                        String lowerCase5 = NvsFxDescription.ParamInfoObject.PARAM_TYPE_STRING.toLowerCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                                        if (Intrinsics.areEqual(attributeValue, lowerCase5)) {
                                            Intrinsics.checkNotNull(name);
                                            String nextText4 = newPullParser.nextText();
                                            Intrinsics.checkNotNullExpressionValue(nextText4, "nextText(...)");
                                            linkedHashMap.put(name, nextText4);
                                        } else {
                                            Intrinsics.checkNotNull(name);
                                            String nextText5 = newPullParser.nextText();
                                            Intrinsics.checkNotNullExpressionValue(nextText5, "nextText(...)");
                                            linkedHashMap.put(name, nextText5);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 == null) {
            return new lte("", linkedHashMap, true);
        }
        kg8.o("XmlFileParser", "parseConfigValueFromXml failure", r11);
        return new lte(r11.getMessage(), null, false);
    }

    @Override // com.oplus.aiunit.vision.j7a
    public final int a(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        String b2 = b(this.f12435a, str);
        b = b2;
        int i = -1;
        if (b2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                newPullParser.setInput(new StringReader(b2));
                newPullParser.nextTag();
                int eventType = newPullParser.getEventType();
                while (true) {
                    if (eventType != 1) {
                        if (2 == eventType && Intrinsics.areEqual("version", newPullParser.getName())) {
                            String nextText = newPullParser.nextText();
                            Intrinsics.checkNotNullExpressionValue(nextText, "nextText(...)");
                            i = Integer.parseInt(nextText);
                            kg8.e("XmlFileParser", "getVersionFromXmlString: version:" + i, null);
                            break;
                        }
                        eventType = newPullParser.next();
                    } else {
                        break;
                    }
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.o("XmlFileParser", "getVersionFromXmlString failure", r3);
            }
        }
        return i;
    }
}
