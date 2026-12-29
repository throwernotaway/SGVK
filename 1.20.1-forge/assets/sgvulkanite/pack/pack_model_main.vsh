
void main() {
    PackVertex v;
    packModelVertex(gl_VertexID, v);
    outPosition = v.position;
    outColor = v.color;
    outUV0 = v.uv0;
    outUV2 = v.uv2;
    outNormal = v.normal;
    outEntity = v.entity;
    outMidTex = v.midTex;
    outTangent = v.tangent;
    outMidBlock = v.midBlock;
}
