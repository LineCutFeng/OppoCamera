package com.oplus.dmp.sdk.search.bean.jsonserializer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.dmp.sdk.search.bean.CommonTermOperand;
import com.oplus.dmp.sdk.search.bean.FullSearchOperand;
import com.oplus.dmp.sdk.search.bean.NearOperand;
import com.oplus.dmp.sdk.search.bean.Operator;
import com.oplus.dmp.sdk.search.bean.SearchExpr;
import com.oplus.dmp.sdk.search.bean.SearchTerm;
import com.oplus.dmp.sdk.search.bean.Symbol;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nSearchExprJsonSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchExprJsonSerializer.kt\ncom/oplus/dmp/sdk/search/bean/jsonserializer/SearchExprJsonSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1549#2:108\n1620#2,3:109\n*S KotlinDebug\n*F\n+ 1 SearchExprJsonSerializer.kt\ncom/oplus/dmp/sdk/search/bean/jsonserializer/SearchExprJsonSerializer\n*L\n81#1:108\n81#1:109,3\n*E\n"})
/* loaded from: classes5.dex */
public final class SearchExprJsonSerializer implements JsonSerializer<SearchExpr> {

    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchTerm.MatchPattern.values().length];
            try {
                iArr[SearchTerm.MatchPattern.TOTAL_HIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchTerm.MatchPattern.PREFIX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchTerm.MatchPattern.SUFFIX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SearchTerm.MatchPattern.SUBSTRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final JsonArray toJsonArray(List<? extends SearchTerm> list) {
        JsonArray jsonArray = new JsonArray();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (SearchTerm searchTerm : list) {
            arrayList.add(toJsonObject(searchTerm));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jsonArray.add((JsonObject) it.next());
        }
        return jsonArray;
    }

    private final JsonObject toJsonObject(SearchTerm searchTerm) {
        int i;
        String str;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("word", searchTerm.word);
        jsonObject.addProperty("wordWeight", Double.valueOf(searchTerm.wordWeight));
        jsonObject.addProperty("field", searchTerm.field);
        jsonObject.addProperty("boost", Double.valueOf(searchTerm.boost));
        jsonObject.addProperty("isSynonym", Boolean.valueOf(searchTerm.isSynonym));
        jsonObject.addProperty("freq", Integer.valueOf(searchTerm.freq));
        jsonObject.addProperty("isRewriteQuery", Boolean.valueOf(searchTerm.isRewriteQuery));
        SearchTerm.MatchPattern matchPattern = searchTerm.matchPattern;
        if (matchPattern == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[matchPattern.ordinal()];
        }
        if (i == 1) {
            str = "TOTAL_HIT";
        } else if (i == 2) {
            str = "PREFIX";
        } else if (i == 3) {
            str = "SUFFIX";
        } else if (i != 4) {
            str = "UNKNOWN";
        } else {
            str = "SUBSTRING";
        }
        jsonObject.addProperty("matchPattern", str);
        return jsonObject;
    }

    public JsonElement serialize(SearchExpr searchExpr, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        if (searchExpr == null) {
            return new JsonObject();
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        Iterator<? super Symbol> it = searchExpr.getExpr().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof CommonTermOperand) {
                arrayList.add(((CommonTermOperand) next).getSearchTerm());
                sb.append("$");
                sb.append(i);
            } else if (next instanceof FullSearchOperand) {
                arrayList.add(FullSearchOperand.INSTANCE.getSearchTerm());
                sb.append("$");
                sb.append(i);
            } else if (next instanceof NearOperand) {
                sb.append("NEAR(");
                NearOperand nearOperand = (NearOperand) next;
                for (SearchTerm searchTerm : nearOperand.getSearchTerms()) {
                    sb.append("$");
                    sb.append(i);
                    sb.append(",");
                    i++;
                    arrayList.add(searchTerm);
                }
                sb.append(nearOperand.getKeepOrder());
                sb.append(",");
                sb.append(nearOperand.getDistance());
                sb.append(")");
            } else if (next instanceof Operator) {
                sb.append(next.toString());
            }
            i++;
        }
        jsonObject.addProperty("expr", sb.toString());
        jsonObject.add("terms", toJsonArray(arrayList));
        return jsonObject;
    }
}
