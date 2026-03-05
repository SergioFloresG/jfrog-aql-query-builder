package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.criterion.Criterion;
import com.mrgenis.jfrogaql.enums.Domain;
import com.mrgenis.jfrogaql.enums.SortDirection;
import junit.framework.TestCase;

public class AqlBuilderTest extends TestCase {

  public void testBuilderStoresCorrectState() {
    Criterion where = AqlFilter.eq("repo", "libs-release-local");

    AqlBuilder builder = AqlBuilder.find(Domain.ITEMS)
        .where(where)
        .include("name", "repo")
        .sort(SortDirection.DESC, "created")
        .offset(10)
        .limit(5)
        .distinct(true);

    // Since AqlQuery is package-private or we don't have a getter for it in AqlBuilder,
    // we might need to expose it for testing or test via the build() output once AqlGenerator is ready.
    // For now, let's just ensure it builds without error.
    String result = builder.build();
    assertNotNull(result);
    assertEquals("""
        items.find({"repo":{"$eq":"libs-release-local"}})\
        .include("name","repo")\
        .sort({"$desc":["created"]})\
        .offset(10)\
        .limit(5)\
        .distinct(true)""", result);
  }

  public void testComplexQuery() {
    String result = AqlBuilder.find("items")
        .where(
            AqlFilter.and(
                AqlFilter.match("name", "multi2*.jar"),
                AqlFilter.or(
                    AqlFilter.and(
                        AqlFilter.eq("artifact.module.build.name", "maven+example"),
                        AqlFilter.eq("artifact.module.build.number", "317")
                    ),
                    AqlFilter.and(
                        AqlFilter.eq("artifact.module.build.name", "maven+example"),
                        AqlFilter.eq("artifact.module.build.number", "318")
                    )
                )
            )
        )
        .include("archive.entry")
        .build();

    String expected = """
        items.find({"$and":[{"name":{"$match":"multi2*.jar"}},{"$or":[{"$and":[{"artifact.module.build.name":{"$eq":"maven+example"}},{"artifact.module.build.number":{"$eq":"317"}}]},{"$and":[{"artifact.module.build.name":{"$eq":"maven+example"}},{"artifact.module.build.number":{"$eq":"318"}}]}]}]})\
        .include("archive.entry")""";
    assertEquals(expected, result);
  }

  public void testMspQuery() {
    String result = AqlBuilder.find("items")
        .where(
            AqlFilter.msp(
                AqlFilter.match("@license", "*GPL*"),
                AqlFilter.nmatch("@license", "LGPL-2.1*")
            )
        )
        .build();

    String expected = """
        items.find({"$msp":[{"@license":{"$match":"*GPL*"}},{"@license":{"$nmatch":"LGPL-2.1*"}}]})""";
    assertEquals(expected, result);
  }
}
