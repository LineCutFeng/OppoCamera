package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import com.oplus.dmp.sdk.search.bean.Operator;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes5.dex */
public class SearchExpr {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final SearchExpr INTERNAL_FULL_SEARCH_EXPR = new Builder(FullSearchOperand.INSTANCE).build();
    public ArrayList<? super Symbol> mExpr;

    /* loaded from: classes5.dex */
    public static class Builder extends ExprBuilder<Operator, Operand> {
        private static final String TAG = "SearchExpr.Builder";

        public Builder(String str, String str2) {
            super(new NearOperand(SearchTerm.buildTermsFrom(str.split(""), str2, 2.147483647E9d, 1.0d)));
        }

        public Builder addExprBoolClause(SearchExpr searchExpr, Operator operator, boolean z) {
            if (searchExpr == null || searchExpr.getExpr().isEmpty()) {
                Logger.i(TAG, "add null or empty Search Expr,just return", new Object[0]);
                return this;
            }
            if (!super.isExprEmpty()) {
                super.addOperator((Builder) operator);
            }
            if (z) {
                super.addLeftBracket();
            }
            addExpr(searchExpr.mExpr);
            if (z) {
                super.addRightBracket();
            }
            return this;
        }

        public Builder addTerm(SearchTerm searchTerm) {
            super.addOperand((Builder) new CommonTermOperand(searchTerm));
            return this;
        }

        public Builder addTermBoolClause(SearchTerm searchTerm, Operator operator) {
            CommonTermOperand commonTermOperand = new CommonTermOperand(searchTerm);
            if (!super.isExprEmpty()) {
                super.addOperator((Builder) operator);
            }
            super.addOperand((Builder) commonTermOperand);
            return this;
        }

        public Builder addTermsBoolClause(List<SearchTerm> list, Operator operator, Operator operator2) {
            return addTermsBoolClause(list, operator, operator2, true);
        }

        public Builder addTermsInDistanceBoolClause(List<SearchTerm> list, int i, Operator operator) {
            if (!super.isExprEmpty()) {
                super.addOperator((Builder) operator);
            }
            super.addOperand((Builder) new NearOperand(list, i));
            return this;
        }

        public Builder andShouldHave(List<SearchTerm> list, Operator operator) {
            return addTermsBoolClause(list, Operator.ANDSHOULD.INSTANCE, operator);
        }

        public Builder andShouldHaveExpr(SearchExpr searchExpr) {
            return addExprBoolClause(searchExpr, Operator.ANDSHOULD.INSTANCE, true);
        }

        public SearchExpr build() {
            return new SearchExpr(buildExpr(), 0);
        }

        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public boolean isExprEmpty() {
            return super.isExprEmpty();
        }

        public Builder mustHave(List<SearchTerm> list, Operator operator) {
            return addTermsBoolClause(list, Operator.AND.INSTANCE, operator);
        }

        public Builder mustHaveExpr(SearchExpr searchExpr) {
            return addExprBoolClause(searchExpr, Operator.AND.INSTANCE, true);
        }

        public Builder mustHaveSubQuery(String str, String str2) {
            List<SearchTerm> buildTermsFrom = SearchTerm.buildTermsFrom(str.split(""), str2, 2.147483647E9d, 1.0d);
            return mustHaveTermsInDistance(buildTermsFrom, buildTermsFrom.size());
        }

        public Builder mustHaveTermsInDistance(List<SearchTerm> list, int i) {
            return addTermsInDistanceBoolClause(list, i, Operator.AND.INSTANCE);
        }

        public Builder orHave(List<SearchTerm> list, Operator operator) {
            return addTermsBoolClause(list, Operator.OR.INSTANCE, operator);
        }

        public Builder orHaveExpr(SearchExpr searchExpr) {
            return addExprBoolClause(searchExpr, Operator.OR.INSTANCE, true);
        }

        public Builder orHaveSubQuery(String str, String str2) {
            List<SearchTerm> buildTermsFrom = SearchTerm.buildTermsFrom(str.split(""), str2, 2.147483647E9d, 1.0d);
            return orHaveTermsInDistance(buildTermsFrom, buildTermsFrom.size());
        }

        public Builder orHaveTermsInDistance(List<SearchTerm> list, int i) {
            return addTermsInDistanceBoolClause(list, i, Operator.OR.INSTANCE);
        }

        public Builder remove(@IntRange(from = 0) int i) {
            this.mExpr.remove(i);
            return this;
        }

        public Builder shouldHaveSubQuery(String str, String str2) {
            List<SearchTerm> buildTermsFrom = SearchTerm.buildTermsFrom(str.split(""), str2, 2.147483647E9d, 1.0d);
            return shouldHaveTermsInDistance(buildTermsFrom, buildTermsFrom.size());
        }

        public Builder shouldHaveTermsInDistance(List<SearchTerm> list, int i) {
            return addTermsInDistanceBoolClause(list, i, Operator.ANDSHOULD.INSTANCE);
        }

        public Builder(Operand operand) {
            super(operand);
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.search.bean.SearchExpr$Builder' to match base method */
        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public ExprBuilder<Operator, Operand> addBrackets() {
            super.addBrackets();
            return this;
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.search.bean.SearchExpr$Builder' to match base method */
        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public ExprBuilder<Operator, Operand> addLeftBracket() {
            super.addLeftBracket();
            return this;
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.search.bean.SearchExpr$Builder' to match base method */
        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public ExprBuilder<Operator, Operand> addOperand(Operand operand) {
            super.addOperand((Builder) operand);
            return this;
        }

        public Builder addOperator(Operator operator, int i) {
            this.mExpr.add(i, operator);
            return this;
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.search.bean.SearchExpr$Builder' to match base method */
        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public ExprBuilder<Operator, Operand> addRightBracket() {
            super.addRightBracket();
            return this;
        }

        public Builder addTermsBoolClause(List<SearchTerm> list, Operator operator, Operator operator2, boolean z) {
            if (list == null || list.isEmpty()) {
                Logger.i(TAG, "add null or empty searchTerms,just skip", new Object[0]);
                return this;
            }
            if (!super.isExprEmpty()) {
                super.addOperator((Builder) operator);
            }
            if (z) {
                super.addLeftBracket();
            }
            for (int i = 0; i < list.size(); i++) {
                super.addOperand((Builder) new CommonTermOperand(list.get(i)));
                if (i != list.size() - 1) {
                    super.addOperator((Builder) operator2);
                }
            }
            if (z) {
                super.addRightBracket();
            }
            return this;
        }

        public Builder andShouldHave(SearchTerm searchTerm) {
            return addTermBoolClause(searchTerm, Operator.ANDSHOULD.INSTANCE);
        }

        public Builder mustHave(SearchTerm searchTerm) {
            return addTermBoolClause(searchTerm, Operator.AND.INSTANCE);
        }

        public Builder orHave(SearchTerm searchTerm) {
            return addTermBoolClause(searchTerm, Operator.OR.INSTANCE);
        }

        public Builder(SearchTerm searchTerm) {
            super(new CommonTermOperand(searchTerm));
        }

        public Builder addOperand(Operand operand, int i) {
            this.mExpr.add(i, operand);
            return this;
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.search.bean.SearchExpr$Builder' to match base method */
        @Override // com.oplus.dmp.sdk.search.bean.ExprBuilder
        public ExprBuilder<Operator, Operand> addOperator(Operator operator) {
            super.addOperator((Builder) operator);
            return this;
        }

        public Builder() {
        }
    }

    public /* synthetic */ SearchExpr(ArrayList arrayList, int i) {
        this(arrayList);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ArrayList<? super Symbol> getExpr() {
        return this.mExpr;
    }

    @NonNull
    public String toString() {
        return GsonHelper.getGsonOfSearchRequest().toJson(this.mExpr);
    }

    private SearchExpr(ArrayList<? super Symbol> arrayList) {
        this.mExpr = arrayList;
    }
}
