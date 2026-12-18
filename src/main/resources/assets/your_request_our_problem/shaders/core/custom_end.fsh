#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <minecraft:matrix.glsl>
#moj_import <minecraft:globals.glsl>

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec4 texProj0;
in float sphericalVertexDistance;
in float cylindricalVertexDistance;

const vec3[] COLORS = vec3[](
   vec3(0.109804, 0.023529, 0.023529),
   vec3(0.094118, 0.011765, 0.094118),
   vec3(0.090196, 0.027451, 0.101961),
   vec3(0.113725, 0.047059, 0.047059),
   vec3(0.098039, 0.062745, 0.117647),
   vec3(0.090196, 0.054902, 0.121569),
   vec3(0.117647, 0.086275, 0.164706),
   vec3(0.152941, 0.094118, 0.125490),
   vec3(0.196078, 0.105882, 0.152941),
   vec3(0.188235, 0.098039, 0.129412),
   vec3(0.149020, 0.133333, 0.137255),
   vec3(0.243137, 0.070588, 0.141176),
   vec3(0.223529, 0.141176, 0.172549),
   vec3(0.321569, 0.047059, 0.196078),
   vec3(0.388235, 0.203922, 0.317647),
   vec3(0.662745, 0.086275, 0.086275)
);

const mat4 SCALE_TRANSLATE = mat4(
    0.5, 0.0, 0.0, 0.25,
    0.0, 0.5, 0.0, 0.25,
    0.0, 0.0, 1.0, 0.0,
    0.0, 0.0, 0.0, 1.0
);

mat4 end_portal_layer(float layer) {
    mat4 translate = mat4(
        1.0, 0.0, 0.0, 17.0 / layer,
        0.0, 1.0, 0.0, (2.0 + layer / 1.5) * (GameTime * 1.5),
        0.0, 0.0, 1.0, 0.0,
        0.0, 0.0, 0.0, 1.0
    );

    mat2 rotate = mat2_rotate_z(radians((layer * layer * 4321.0 + layer * 9.0) * 2.0));

    mat2 scale = mat2((4.5 - layer / 4.0) * 2.0);

    return mat4(scale * rotate) * translate * SCALE_TRANSLATE;
}

out vec4 fragColor;

void main() {
    vec3 color = textureProj(Sampler0, texProj0).rgb * COLORS[0];
    for (int i = 0; i < PORTAL_LAYERS; i++) {
        color += textureProj(Sampler1, texProj0 * end_portal_layer(float(i + 1))).rgb * COLORS[i];
    }
    fragColor = apply_fog(vec4(color, 1.0), sphericalVertexDistance, cylindricalVertexDistance, FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}
