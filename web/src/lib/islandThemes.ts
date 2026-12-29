// Auto-extracted 1-to-1 exact hex palettes from IslandWorldMapComponents.kt (APK)

export interface BiomeSwatch {
  bannerStart: string;
  bannerMid: string;
  bannerEnd: string;
  bannerAccent: string;
  landHighlight: string;
  landTop: string;
  landPatch: string;
  landDark: string;
  cliffLight: string;
  cliffFront: string;
  cliffShadow: string;
  propPrimary: string;
  propSecondary: string;
  treeLight: string;
  treeDark: string;
}

export interface ExactIslandTheme extends BiomeSwatch {
  eraLabel: string;
  oceanColor: string;
  oceanWaveColor: string;
  shallowHaloColor: string;
  roadFill: string;
  roadBorder: string;
  roadDash: string;
  bridgeWood: string;
  bridgeRail: string;
  activeHexTint: string;
  activeHexIconTint: string;
  isDarkFace: boolean;
}

const ERA_META: Record<number, {
  eraKey: string;
  eraLabel: string;
  oceanColor: string;
  oceanWaveColor: string;
  shallowHaloColor: string;
  activeHexTint: string;
  activeHexIconTint: string;
  isDarkFace: boolean;
}> = {
  1: { eraKey: "ERA_1_NATURAL_DAWN", eraLabel: "ERA I · ALAM MURNI & FAJAR", oceanColor: "#29ACE6", oceanWaveColor: "#1D96CF", shallowHaloColor: "#56C9F5", activeHexTint: "#F3E8FF", activeHexIconTint: "#7C3AED", isDarkFace: false },
  2: { eraKey: "ERA_2_ANCIENT_PREHISTORIC", eraLabel: "ERA II · PERADABAN PURBA", oceanColor: "#2BA8D8", oceanWaveColor: "#1F92BF", shallowHaloColor: "#62C8EB", activeHexTint: "#FFF1E0", activeHexIconTint: "#D97706", isDarkFace: false },
  3: { eraKey: "ERA_3_CLASSICAL_WONDERS", eraLabel: "ERA III · KEAJAIBAN KLASIK", oceanColor: "#28A4DC", oceanWaveColor: "#1D8EC4", shallowHaloColor: "#5ECAF2", activeHexTint: "#FFF6DC", activeHexIconTint: "#D97706", isDarkFace: false },
  4: { eraKey: "ERA_4_STEAMPUNK_MARITIME", eraLabel: "ERA IV · MARITIM & STEAMPUNK", oceanColor: "#2598CC", oceanWaveColor: "#1B82B3", shallowHaloColor: "#59BFE8", activeHexTint: "#E3F7F4", activeHexIconTint: "#0F766E", isDarkFace: true },
  5: { eraKey: "ERA_5_FUTURISTIC_NEON", eraLabel: "ERA V · METROPOLIS FUTURISTIK", oceanColor: "#2288C8", oceanWaveColor: "#1873AD", shallowHaloColor: "#54B6EB", activeHexTint: "#E0F7FA", activeHexIconTint: "#0284C7", isDarkFace: true },
  6: { eraKey: "ERA_6_MYTHIC_COSMOS", eraLabel: "ERA VI · MITOLOGI & KOSMOS", oceanColor: "#497AD8", oceanWaveColor: "#3A67BF", shallowHaloColor: "#7CA7F2", activeHexTint: "#F3EBFF", activeHexIconTint: "#7C3AED", isDarkFace: true },
};

const SWATCHES: Record<string, BiomeSwatch[]> = {
  "ERA_1_NATURAL_DAWN": [
    {
      "bannerStart": "#1F4A14",
      "bannerMid": "#285C1B",
      "bannerEnd": "#347323",
      "bannerAccent": "#A8F060",
      "landHighlight": "#BBE665",
      "landTop": "#99CC3B",
      "landPatch": "#84B82E",
      "landDark": "#6B9E1E",
      "cliffLight": "#C48646",
      "cliffFront": "#A86E32",
      "cliffShadow": "#7D4D1E",
      "propPrimary": "#C86424",
      "propSecondary": "#7D8A99",
      "treeLight": "#73A836",
      "treeDark": "#4F7A22"
    },
    {
      "bannerStart": "#15523A",
      "bannerMid": "#1C6B4B",
      "bannerEnd": "#24855E",
      "bannerAccent": "#95F5C2",
      "landHighlight": "#9FE38E",
      "landTop": "#74C967",
      "landPatch": "#5EB354",
      "landDark": "#479440",
      "cliffLight": "#C9A173",
      "cliffFront": "#A88055",
      "cliffShadow": "#7D5C38",
      "propPrimary": "#D96E32",
      "propSecondary": "#8C6239",
      "treeLight": "#56B35F",
      "treeDark": "#3A8542"
    },
    {
      "bannerStart": "#164A32",
      "bannerMid": "#1F6344",
      "bannerEnd": "#297D57",
      "bannerAccent": "#B5F279",
      "landHighlight": "#8AD47D",
      "landTop": "#5BB35E",
      "landPatch": "#47964B",
      "landDark": "#367A3A",
      "cliffLight": "#95A39B",
      "cliffFront": "#75857C",
      "cliffShadow": "#536159",
      "propPrimary": "#3A8536",
      "propSecondary": "#8C98A6",
      "treeLight": "#49A84C",
      "treeDark": "#2E7831"
    },
    {
      "bannerStart": "#124D5C",
      "bannerMid": "#19667A",
      "bannerEnd": "#228199",
      "bannerAccent": "#8CF0FF",
      "landHighlight": "#9AE0B5",
      "landTop": "#6CC998",
      "landPatch": "#53B082",
      "landDark": "#3E9169",
      "cliffLight": "#8CA4B3",
      "cliffFront": "#6E8899",
      "cliffShadow": "#4F6675",
      "propPrimary": "#B8632C",
      "propSecondary": "#56C9F5",
      "treeLight": "#4EB888",
      "treeDark": "#338A64"
    },
    {
      "bannerStart": "#6B3E16",
      "bannerMid": "#874F1E",
      "bannerEnd": "#A36126",
      "bannerAccent": "#FFD875",
      "landHighlight": "#E8D574",
      "landTop": "#D4BA50",
      "landPatch": "#BFA13B",
      "landDark": "#A38529",
      "cliffLight": "#C4794B",
      "cliffFront": "#A65E34",
      "cliffShadow": "#7D4220",
      "propPrimary": "#B55D28",
      "propSecondary": "#FF8C42",
      "treeLight": "#CC7A29",
      "treeDark": "#9E5518"
    },
    {
      "bannerStart": "#7A5314",
      "bannerMid": "#996A1C",
      "bannerEnd": "#B88125",
      "bannerAccent": "#FFE58F",
      "landHighlight": "#FFEAB0",
      "landTop": "#F2D488",
      "landPatch": "#E0BD6C",
      "landDark": "#C7A150",
      "cliffLight": "#D9AE73",
      "cliffFront": "#BF9256",
      "cliffShadow": "#966E3A",
      "propPrimary": "#D9843B",
      "propSecondary": "#56CCF2",
      "treeLight": "#5BB53C",
      "treeDark": "#3E8526"
    },
    {
      "bannerStart": "#7D241C",
      "bannerMid": "#9E2F24",
      "bannerEnd": "#BF3B2E",
      "bannerAccent": "#FFD166",
      "landHighlight": "#AED95B",
      "landTop": "#8BBF3B",
      "landPatch": "#D97254",
      "landDark": "#6A9428",
      "cliffLight": "#C76B4B",
      "cliffFront": "#A85236",
      "cliffShadow": "#7D3822",
      "propPrimary": "#E63946",
      "propSecondary": "#FF9F1C",
      "treeLight": "#69A832",
      "treeDark": "#46781E"
    },
    {
      "bannerStart": "#7A351E",
      "bannerMid": "#994528",
      "bannerEnd": "#B85633",
      "bannerAccent": "#FFD685",
      "landHighlight": "#F5D5A6",
      "landTop": "#E3BA84",
      "landPatch": "#CCA06A",
      "landDark": "#B08450",
      "cliffLight": "#B39B84",
      "cliffFront": "#947D68",
      "cliffShadow": "#6E5A49",
      "propPrimary": "#E94F37",
      "propSecondary": "#3A86FF",
      "treeLight": "#68A347",
      "treeDark": "#48782E"
    },
    {
      "bannerStart": "#785A10",
      "bannerMid": "#967216",
      "bannerEnd": "#B58C1E",
      "bannerAccent": "#FFF08A",
      "landHighlight": "#FFEA8A",
      "landTop": "#EBC954",
      "landPatch": "#D6B13E",
      "landDark": "#BA962B",
      "cliffLight": "#C98A4E",
      "cliffFront": "#AD6F36",
      "cliffShadow": "#855222",
      "propPrimary": "#C84B31",
      "propSecondary": "#FFD166",
      "treeLight": "#78A83B",
      "treeDark": "#547D26"
    },
    {
      "bannerStart": "#6E2B5B",
      "bannerMid": "#8C3975",
      "bannerEnd": "#AB498F",
      "bannerAccent": "#FFCCE5",
      "landHighlight": "#FAD4E8",
      "landTop": "#EBB4D2",
      "landPatch": "#D998BE",
      "landDark": "#C27CA6",
      "cliffLight": "#C9A6B5",
      "cliffFront": "#A88595",
      "cliffShadow": "#826271",
      "propPrimary": "#E06D94",
      "propSecondary": "#B388FF",
      "treeLight": "#FF85B3",
      "treeDark": "#D95B8A"
    },
    {
      "bannerStart": "#14544E",
      "bannerMid": "#1B6E66",
      "bannerEnd": "#248A80",
      "bannerAccent": "#FFB8D6",
      "landHighlight": "#8AE0C8",
      "landTop": "#5DC4AA",
      "landPatch": "#47A890",
      "landDark": "#358A75",
      "cliffLight": "#78A199",
      "cliffFront": "#5C827B",
      "cliffShadow": "#42635D",
      "propPrimary": "#FF85B3",
      "propSecondary": "#47C5EC",
      "treeLight": "#46A884",
      "treeDark": "#2E7D60"
    },
    {
      "bannerStart": "#802B26",
      "bannerMid": "#A13832",
      "bannerEnd": "#C2463E",
      "bannerAccent": "#FFE599",
      "landHighlight": "#FFF2CC",
      "landTop": "#F2DDA6",
      "landPatch": "#DFC588",
      "landDark": "#C7AA6D",
      "cliffLight": "#D9876C",
      "cliffFront": "#BA6B52",
      "cliffShadow": "#8F4C38",
      "propPrimary": "#E0483E",
      "propSecondary": "#FFE066",
      "treeLight": "#5EA844",
      "treeDark": "#407D2B"
    },
    {
      "bannerStart": "#1E4363",
      "bannerMid": "#275880",
      "bannerEnd": "#326E9E",
      "bannerAccent": "#A6E1FF",
      "landHighlight": "#A9D1AE",
      "landTop": "#86B88E",
      "landPatch": "#6FA178",
      "landDark": "#588761",
      "cliffLight": "#8C9BA8",
      "cliffFront": "#6D7D8C",
      "cliffShadow": "#505E6B",
      "propPrimary": "#3A7CA5",
      "propSecondary": "#FF9F1C",
      "treeLight": "#548A62",
      "treeDark": "#3A6646"
    },
    {
      "bannerStart": "#1D4961",
      "bannerMid": "#265F7D",
      "bannerEnd": "#327699",
      "bannerAccent": "#D4F5FF",
      "landHighlight": "#F2FAFF",
      "landTop": "#D8EFF7",
      "landPatch": "#BEDEEB",
      "landDark": "#9EC7D9",
      "cliffLight": "#8A9BA8",
      "cliffFront": "#697B8A",
      "cliffShadow": "#4C5B69",
      "propPrimary": "#9C5221",
      "propSecondary": "#E0F7FA",
      "treeLight": "#4D947E",
      "treeDark": "#326B5A"
    },
    {
      "bannerStart": "#4A2B7A",
      "bannerMid": "#613B9C",
      "bannerEnd": "#794CBD",
      "bannerAccent": "#FFE66D",
      "landHighlight": "#C2F09C",
      "landTop": "#99DE73",
      "landPatch": "#82C961",
      "landDark": "#69B04A",
      "cliffLight": "#A898C4",
      "cliffFront": "#8A7AA6",
      "cliffShadow": "#695A82",
      "propPrimary": "#FF595E",
      "propSecondary": "#9B5DE5",
      "treeLight": "#66C76B",
      "treeDark": "#469E4B"
    },
    {
      "bannerStart": "#802A1B",
      "bannerMid": "#A33724",
      "bannerEnd": "#C4462F",
      "bannerAccent": "#FFE07D",
      "landHighlight": "#FFD89C",
      "landTop": "#F0BC73",
      "landPatch": "#DBA056",
      "landDark": "#BF833D",
      "cliffLight": "#C97255",
      "cliffFront": "#A8583B",
      "cliffShadow": "#7D3C25",
      "propPrimary": "#C83E31",
      "propSecondary": "#F2C14E",
      "treeLight": "#D97C32",
      "treeDark": "#A6551B"
    }
  ],
  "ERA_2_ANCIENT_PREHISTORIC": [
    {
      "bannerStart": "#6E3814",
      "bannerMid": "#8C491B",
      "bannerEnd": "#A85B24",
      "bannerAccent": "#FFD57A",
      "landHighlight": "#F0C975",
      "landTop": "#DEB057",
      "landPatch": "#C9963E",
      "landDark": "#AD7C2A",
      "cliffLight": "#C97B47",
      "cliffFront": "#A85E30",
      "cliffShadow": "#7D411D",
      "propPrimary": "#D4742E",
      "propSecondary": "#FFD166",
      "treeLight": "#87A836",
      "treeDark": "#628022"
    },
    {
      "bannerStart": "#4A2522",
      "bannerMid": "#63322D",
      "bannerEnd": "#7D403A",
      "bannerAccent": "#FF9E5E",
      "landHighlight": "#A89B96",
      "landTop": "#8C7E79",
      "landPatch": "#736560",
      "landDark": "#5C4F4B",
      "cliffLight": "#756864",
      "cliffFront": "#594D4A",
      "cliffShadow": "#3E3533",
      "propPrimary": "#FF6D00",
      "propSecondary": "#FFD166",
      "treeLight": "#6D8C46",
      "treeDark": "#4E6930"
    },
    {
      "bannerStart": "#3B4D36",
      "bannerMid": "#4D6646",
      "bannerEnd": "#618059",
      "bannerAccent": "#D4F29E",
      "landHighlight": "#B5CF7E",
      "landTop": "#95B35D",
      "landPatch": "#7E9C48",
      "landDark": "#668236",
      "cliffLight": "#A3A8A1",
      "cliffFront": "#838A81",
      "cliffShadow": "#60665E",
      "propPrimary": "#8A95A2",
      "propSecondary": "#D4742E",
      "treeLight": "#6A943E",
      "treeDark": "#4B6E29"
    },
    {
      "bannerStart": "#75301C",
      "bannerMid": "#943E25",
      "bannerEnd": "#B34D2F",
      "bannerAccent": "#FFCF87",
      "landHighlight": "#F2BE96",
      "landTop": "#E09F72",
      "landPatch": "#C98457",
      "landDark": "#AD6B42",
      "cliffLight": "#C4684B",
      "cliffFront": "#A34F36",
      "cliffShadow": "#7A3622",
      "propPrimary": "#A65E2E",
      "propSecondary": "#3FA7D6",
      "treeLight": "#7CA344",
      "treeDark": "#587A2C"
    },
    {
      "bannerStart": "#1F4F38",
      "bannerMid": "#29694B",
      "bannerEnd": "#34825E",
      "bannerAccent": "#A6F5B8",
      "landHighlight": "#94D685",
      "landTop": "#6CB865",
      "landPatch": "#559E50",
      "landDark": "#40823C",
      "cliffLight": "#8C7B65",
      "cliffFront": "#6E5E4B",
      "cliffShadow": "#4F4234",
      "propPrimary": "#D98236",
      "propSecondary": "#52D1F2",
      "treeLight": "#48A352",
      "treeDark": "#2E7537"
    }
  ],
  "ERA_3_CLASSICAL_WONDERS": [
    {
      "bannerStart": "#7A4B12",
      "bannerMid": "#996018",
      "bannerEnd": "#B57622",
      "bannerAccent": "#FFE082",
      "landHighlight": "#FFE49E",
      "landTop": "#F0C973",
      "landPatch": "#DDB154",
      "landDark": "#C4963B",
      "cliffLight": "#D49650",
      "cliffFront": "#B5783A",
      "cliffShadow": "#875321",
      "propPrimary": "#E5B552",
      "propSecondary": "#52D1F2",
      "treeLight": "#6FA84B",
      "treeDark": "#4A7F2E"
    },
    {
      "bannerStart": "#7A1F1F",
      "bannerMid": "#9C2929",
      "bannerEnd": "#BD3535",
      "bannerAccent": "#FFE082",
      "landHighlight": "#AEE092",
      "landTop": "#87C46C",
      "landPatch": "#6FA856",
      "landDark": "#568C40",
      "cliffLight": "#C49B7A",
      "cliffFront": "#A37B5C",
      "cliffShadow": "#7A593F",
      "propPrimary": "#C83E31",
      "propSecondary": "#F2C14E",
      "treeLight": "#5EA853",
      "treeDark": "#3D7D35"
    },
    {
      "bannerStart": "#2B4A54",
      "bannerMid": "#39616E",
      "bannerEnd": "#487A8A",
      "bannerAccent": "#C4F0FF",
      "landHighlight": "#B8DED0",
      "landTop": "#92C4B4",
      "landPatch": "#78AB9B",
      "landDark": "#5E8F80",
      "cliffLight": "#95A3AD",
      "cliffFront": "#758591",
      "cliffShadow": "#54636E",
      "propPrimary": "#C84B31",
      "propSecondary": "#F2C14E",
      "treeLight": "#58997B",
      "treeDark": "#3A7057"
    },
    {
      "bannerStart": "#7D3A21",
      "bannerMid": "#9E4B2C",
      "bannerEnd": "#BF5D39",
      "bannerAccent": "#FFD88A",
      "landHighlight": "#F5D2A4",
      "landTop": "#E3B67D",
      "landPatch": "#CC9B60",
      "landDark": "#B08048",
      "cliffLight": "#C47F5A",
      "cliffFront": "#A36240",
      "cliffShadow": "#784429",
      "propPrimary": "#D9534F",
      "propSecondary": "#F0AD4E",
      "treeLight": "#6CA348",
      "treeDark": "#4A782D"
    },
    {
      "bannerStart": "#28467A",
      "bannerMid": "#355C9E",
      "bannerEnd": "#4372C2",
      "bannerAccent": "#FFCCE0",
      "landHighlight": "#E8E4F7",
      "landTop": "#D2CEF0",
      "landPatch": "#B8B3DE",
      "landDark": "#9D97C7",
      "cliffLight": "#A3A8BD",
      "cliffFront": "#8389A1",
      "cliffShadow": "#61677D",
      "propPrimary": "#3A7CA5",
      "propSecondary": "#FF85B3",
      "treeLight": "#FF85B3",
      "treeDark": "#D45B89"
    }
  ],
  "ERA_4_STEAMPUNK_MARITIME": [
    {
      "bannerStart": "#14423C",
      "bannerMid": "#1C5A52",
      "bannerEnd": "#247066",
      "bannerAccent": "#F5C156",
      "landHighlight": "#AAD96A",
      "landTop": "#84BE44",
      "landPatch": "#6FA334",
      "landDark": "#578524",
      "cliffLight": "#D18A52",
      "cliffFront": "#BA733E",
      "cliffShadow": "#874D24",
      "propPrimary": "#C85A32",
      "propSecondary": "#E0A938",
      "treeLight": "#619C42",
      "treeDark": "#3E6E28"
    },
    {
      "bannerStart": "#2A3B4D",
      "bannerMid": "#384F66",
      "bannerEnd": "#476380",
      "bannerAccent": "#FFD166",
      "landHighlight": "#D6CFC4",
      "landTop": "#BFB6A8",
      "landPatch": "#A69C8E",
      "landDark": "#8C8274",
      "cliffLight": "#968577",
      "cliffFront": "#78685B",
      "cliffShadow": "#574A40",
      "propPrimary": "#D99A2B",
      "propSecondary": "#3AAFA9",
      "treeLight": "#5E8C61",
      "treeDark": "#3F6642"
    },
    {
      "bannerStart": "#6B3A19",
      "bannerMid": "#8A4C22",
      "bannerEnd": "#A85E2C",
      "bannerAccent": "#FFE082",
      "landHighlight": "#F2D08C",
      "landTop": "#DFB567",
      "landPatch": "#C79B4C",
      "landDark": "#AD8136",
      "cliffLight": "#C47A4B",
      "cliffFront": "#A35D33",
      "cliffShadow": "#784020",
      "propPrimary": "#B83B28",
      "propSecondary": "#E0A938",
      "treeLight": "#749E44",
      "treeDark": "#51752B"
    },
    {
      "bannerStart": "#174A47",
      "bannerMid": "#1F635F",
      "bannerEnd": "#297D78",
      "bannerAccent": "#FFD670",
      "landHighlight": "#94DBA8",
      "landTop": "#69BF84",
      "landPatch": "#52A36C",
      "landDark": "#3D8554",
      "cliffLight": "#B5865E",
      "cliffFront": "#966945",
      "cliffShadow": "#6E4B2E",
      "propPrimary": "#E05D44",
      "propSecondary": "#F5C758",
      "treeLight": "#4EA66B",
      "treeDark": "#32784A"
    }
  ],
  "ERA_5_FUTURISTIC_NEON": [
    {
      "bannerStart": "#122645",
      "bannerMid": "#193763",
      "bannerEnd": "#1F4B7E",
      "bannerAccent": "#5CE1E6",
      "landHighlight": "#8EE0B8",
      "landTop": "#66C79A",
      "landPatch": "#52B286",
      "landDark": "#3B946B",
      "cliffLight": "#7894B2",
      "cliffFront": "#5C7794",
      "cliffShadow": "#3C526B",
      "propPrimary": "#E2F1F8",
      "propSecondary": "#22C3D6",
      "treeLight": "#52BF98",
      "treeDark": "#338C6D"
    },
    {
      "bannerStart": "#1C3559",
      "bannerMid": "#264878",
      "bannerEnd": "#315B96",
      "bannerAccent": "#FFD166",
      "landHighlight": "#FFE5A6",
      "landTop": "#EEC975",
      "landPatch": "#D9B159",
      "landDark": "#BF9640",
      "cliffLight": "#8599B2",
      "cliffFront": "#667B94",
      "cliffShadow": "#485A70",
      "propPrimary": "#1E88E5",
      "propSecondary": "#5CE1E6",
      "treeLight": "#54B89B",
      "treeDark": "#368A72"
    },
    {
      "bannerStart": "#163A5F",
      "bannerMid": "#1E4F80",
      "bannerEnd": "#2865A1",
      "bannerAccent": "#99F3FF",
      "landHighlight": "#EBF7FF",
      "landTop": "#CDE8FA",
      "landPatch": "#AED4F0",
      "landDark": "#8DBBE0",
      "cliffLight": "#7D9BB8",
      "cliffFront": "#5F7D99",
      "cliffShadow": "#415B75",
      "propPrimary": "#FFFFFF",
      "propSecondary": "#00D4FF",
      "treeLight": "#4EB8CC",
      "treeDark": "#318699"
    },
    {
      "bannerStart": "#251A4D",
      "bannerMid": "#34256B",
      "bannerEnd": "#45328A",
      "bannerAccent": "#66F7FF",
      "landHighlight": "#C4B8F2",
      "landTop": "#A294DE",
      "landPatch": "#8878C7",
      "landDark": "#6E5EAD",
      "cliffLight": "#7D78A6",
      "cliffFront": "#5E5A85",
      "cliffShadow": "#423F63",
      "propPrimary": "#FFFFFF",
      "propSecondary": "#FF5E99",
      "treeLight": "#5CE1E6",
      "treeDark": "#38A6B0"
    },
    {
      "bannerStart": "#0D3B4C",
      "bannerMid": "#13546B",
      "bannerEnd": "#1A6D8A",
      "bannerAccent": "#7FFFD4",
      "landHighlight": "#9AF0E4",
      "landTop": "#69D4C8",
      "landPatch": "#4EBAB0",
      "landDark": "#359990",
      "cliffLight": "#5A8DA6",
      "cliffFront": "#417087",
      "cliffShadow": "#2A5063",
      "propPrimary": "#E6FAFC",
      "propSecondary": "#00E5FF",
      "treeLight": "#4CD4B0",
      "treeDark": "#2C9C82"
    },
    {
      "bannerStart": "#144536",
      "bannerMid": "#1C5E4A",
      "bannerEnd": "#25785F",
      "bannerAccent": "#9BF6B0",
      "landHighlight": "#B4F09C",
      "landTop": "#88D46E",
      "landPatch": "#6EB856",
      "landDark": "#51993D",
      "cliffLight": "#8DA399",
      "cliffFront": "#6E857B",
      "cliffShadow": "#4E635A",
      "propPrimary": "#F4FAFC",
      "propSecondary": "#26D6A8",
      "treeLight": "#57C978",
      "treeDark": "#359454"
    },
    {
      "bannerStart": "#1E293B",
      "bannerMid": "#2B3B52",
      "bannerEnd": "#3A4E6B",
      "bannerAccent": "#38BDF8",
      "landHighlight": "#DCE6F2",
      "landTop": "#BACBE0",
      "landPatch": "#9CB2CC",
      "landDark": "#7E96B5",
      "cliffLight": "#64748B",
      "cliffFront": "#475569",
      "cliffShadow": "#334155",
      "propPrimary": "#F8FAFC",
      "propSecondary": "#38BDF8",
      "treeLight": "#4DB6AC",
      "treeDark": "#2D8A82"
    },
    {
      "bannerStart": "#311B47",
      "bannerMid": "#472766",
      "bannerEnd": "#5E3585",
      "bannerAccent": "#FFB3D9",
      "landHighlight": "#F5D0E6",
      "landTop": "#E3A8CC",
      "landPatch": "#CC8AB3",
      "landDark": "#B06D97",
      "cliffLight": "#876E9C",
      "cliffFront": "#69527D",
      "cliffShadow": "#4B385C",
      "propPrimary": "#FFFFFF",
      "propSecondary": "#5CE1E6",
      "treeLight": "#70D6E0",
      "treeDark": "#42A1B0"
    }
  ],
  "ERA_6_MYTHIC_COSMOS": [
    {
      "bannerStart": "#2C1B54",
      "bannerMid": "#3E2773",
      "bannerEnd": "#513494",
      "bannerAccent": "#FFD875",
      "landHighlight": "#9EE3C4",
      "landTop": "#78CCA6",
      "landPatch": "#62B590",
      "landDark": "#4A9674",
      "cliffLight": "#9E89C9",
      "cliffFront": "#846EB0",
      "cliffShadow": "#5D4885",
      "propPrimary": "#FFD166",
      "propSecondary": "#9B72E0",
      "treeLight": "#5FC4A0",
      "treeDark": "#3E9475"
    },
    {
      "bannerStart": "#3B185F",
      "bannerMid": "#512282",
      "bannerEnd": "#682EA6",
      "bannerAccent": "#80FFEA",
      "landHighlight": "#D6B3FF",
      "landTop": "#B58AF2",
      "landPatch": "#9A6CD9",
      "landDark": "#7F52BD",
      "cliffLight": "#8C73B8",
      "cliffFront": "#6D5499",
      "cliffShadow": "#4E3A73",
      "propPrimary": "#64FFDA",
      "propSecondary": "#FFD166",
      "treeLight": "#64DFDF",
      "treeDark": "#42A8B5"
    },
    {
      "bannerStart": "#6E2236",
      "bannerMid": "#8F2E47",
      "bannerEnd": "#B03B59",
      "bannerAccent": "#FFE58F",
      "landHighlight": "#FFE8B8",
      "landTop": "#F5CC84",
      "landPatch": "#E0B163",
      "landDark": "#C79648",
      "cliffLight": "#C98B7D",
      "cliffFront": "#A86C5E",
      "cliffShadow": "#7D4B40",
      "propPrimary": "#FF6B6B",
      "propSecondary": "#FFD166",
      "treeLight": "#FF9F68",
      "treeDark": "#D46A42"
    },
    {
      "bannerStart": "#1F2B5E",
      "bannerMid": "#2B3C80",
      "bannerEnd": "#384EA3",
      "bannerAccent": "#FFE599",
      "landHighlight": "#F5F2FF",
      "landTop": "#DFDAF5",
      "landPatch": "#C7C0E8",
      "landDark": "#ACA4D6",
      "cliffLight": "#9B9AC4",
      "cliffFront": "#7B7AA6",
      "cliffShadow": "#5A5982",
      "propPrimary": "#FFD166",
      "propSecondary": "#7C4DFF",
      "treeLight": "#78B7FA",
      "treeDark": "#4E86C7"
    }
  ]
};

export function getExactEraOcean(hskLevel: number) {
  return ERA_META[hskLevel] || ERA_META[1];
}

export function getExactIslandTheme(unitNumber: number, hskLevel: number): ExactIslandTheme {
  const meta = ERA_META[hskLevel] || ERA_META[1];
  const list = SWATCHES[meta.eraKey] || SWATCHES.ERA_1_NATURAL_DAWN;
  const idx = hskLevel === 1
    ? ((unitNumber - 1) % list.length + list.length) % list.length
    : (unitNumber % list.length + list.length) % list.length;
  const sw = list[idx] || list[0];
  return {
    ...sw,
    eraLabel: meta.eraLabel,
    oceanColor: meta.oceanColor,
    oceanWaveColor: meta.oceanWaveColor,
    shallowHaloColor: meta.shallowHaloColor,
    roadFill: "#F7E5CB",
    roadBorder: "#DFC49E",
    roadDash: "#B58A5E",
    bridgeWood: "#B87643",
    bridgeRail: "#8C5226",
    activeHexTint: meta.activeHexTint,
    activeHexIconTint: meta.activeHexIconTint,
    isDarkFace: meta.isDarkFace,
  };
}
