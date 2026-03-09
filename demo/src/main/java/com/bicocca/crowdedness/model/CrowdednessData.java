package com.bicocca.crowdedness.model;

import org.springframework.data.annotation.Id;

import com.mongodb.lang.Nullable;

public class CrowdednessData {
    @Id
  public @Nullable String id;

  public String data;
  public String ora;
  public String luogo;
  public String crowdedness;


  public CrowdednessData() {}

  public CrowdednessData(String data, String ora, String luogo, String crowdedness) {
    this.data = data;
    this.ora = ora;
    this.luogo = luogo;
    this.crowdedness = crowdedness;
  }

  @Override
  public String toString() {
    return String.format(
        "CrowdednessData[id=%s, data='%s', ora='%s', luogo='%s', crowdedness='%s']",
        id, data, ora, luogo, crowdedness);
  }
}
