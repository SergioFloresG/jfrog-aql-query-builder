package com.mrgenis.jfrogaql;

import com.mrgenis.jfrogaql.enums.SortDirection;
import junit.framework.TestCase;

public class AqlExamplesTest extends TestCase {

  public void testEmptyQuery() {
    String query = AqlBuilder.find("items").build();
    assertEquals("items.find({})", query);
  }

  public void testExample1() {
    String query = AqlBuilder.find("items")
        .where(AqlFilter.eq("@build.name", "artifactory"))
        .build();
    assertEquals("""
        items.find({"@build.name":{"$eq":"artifactory"}})""", query);
  }

  public void testExample2() {
    String query = AqlBuilder.find("builds")
        .where(AqlFilter.nmatch("module.dependency.item.@license", "Apache-*"))
        .build();
    assertEquals("""
        builds.find({"module.dependency.item.@license":{"$nmatch":"Apache-*"}})""", query);
  }

  public void testExample3() {
    String query = AqlBuilder.find("items")
        .where(
            AqlFilter.and(
                AqlFilter.eq("archive.entry.name", "Main.class"),
                AqlFilter.eq("archive.entry.path", "org/artifactory")
            )
        )
        .build();
    assertEquals("""
            items.find({"$and":[{"archive.entry.name":{"$eq":"Main.class"}},{"archive.entry.path":{"$eq":"org/artifactory"}}]})""",
        query);
  }

  public void testExample4() {
    String query = AqlBuilder.find("archive.entries")
        .where(
            AqlFilter.and(
                AqlFilter.eq("archive.item.name", "Artifactory.jar"),
                AqlFilter.eq("archive.item.artifact.module.build.name", "Artifactory"),
                AqlFilter.eq("archive.item.artifact.module.build.number", "521")
            )
        )
        .build();
    assertEquals("""
            archive.entries.find({"$and":[{"archive.item.name":{"$eq":"Artifactory.jar"}},{"archive.item.artifact.module.build.name":{"$eq":"Artifactory"}},{"archive.item.artifact.module.build.number":{"$eq":"521"}}]})""",
        query);
  }

  public void testExample5() {
    String query = AqlBuilder.find("items")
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
    assertEquals("""
        items.find({"$and":[{"name":{"$match":"multi2*.jar"}},{"$or":[{"$and":[{"artifact.module.build.name":{"$eq":"maven+example"}},{"artifact.module.build.number":{"$eq":"317"}}]},{"$and":[{"artifact.module.build.name":{"$eq":"maven+example"}},{"artifact.module.build.number":{"$eq":"318"}}]}]}]})\
        .include("archive.entry")""", query);
  }

  public void testExample6() {
    String query = AqlBuilder.find("items")
        .where(AqlFilter.eq("repo", "libs-release-local"))
        .sort(SortDirection.DESC, "created")
        .build();
    assertEquals("""
        items.find({"repo":{"$eq":"libs-release-local"}}).sort({"$desc":["created"]})""", query);
  }

  public void testExample7() {
    String query = AqlBuilder.find("items")
        .where(AqlFilter.eq("repo", "libs-release-local"))
        .offset(50)
        .limit(25)
        .build();
    assertEquals("""
        items.find({"repo":{"$eq":"libs-release-local"}}).offset(50).limit(25)""", query);
  }

  public void testExample8() {
    String query = AqlBuilder.find("items")
        .where(
            AqlFilter.and(
                AqlFilter.eq("repo", "libs-release-local"),
                AqlFilter.match("name", "*.jar")
            )
        )
        .include("name", "path", "size", "created")
        .sort(SortDirection.DESC, "created")
        .offset(0)
        .limit(100)
        .build();
    assertEquals("""
        items.find({"$and":[{"repo":{"$eq":"libs-release-local"}},{"name":{"$match":"*.jar"}}]})\
        .include("name","path","size","created")\
        .sort({"$desc":["created"]})\
        .offset(0)\
        .limit(100)""", query);
  }
}
