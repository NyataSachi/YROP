// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelserpent_segment<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "serpent_segment"), "main");
	private final ModelPart main;
	private final ModelPart bone;

	public Modelserpent_segment(ModelPart root) {
		this.main = root.getChild("main");
		this.bone = this.main.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition main = partdefinition.addOrReplaceChild("main",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-6.0F, -10.0F, -7.0F, 12.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 17)
						.addBox(-6.0F, -10.0F, 0.4F, 12.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(56, 55)
						.addBox(-3.0F, -8.0F, -0.6F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(56, 55)
						.addBox(-3.0F, -8.0F, -7.6F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(34, 60)
						.addBox(-3.0F, -8.0F, 6.8F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, -0.1F));

		PartDefinition bone = main.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, -7.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(56, 44).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 6.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.7089F, -14.769F, 10.9F, 0.0F, 0.0F, -0.9599F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(0, 51).addBox(-2.0F, -14.0F, 0.5F, 3.0F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -2.5F, 7.4F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(38, 36).addBox(-2.0F, -14.0F, 0.5F, 3.0F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(56, 22).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 6.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.7089F, -14.269F, 3.5F, 0.0F, 0.0F, -0.9599F));

		PartDefinition cube_r5 = bone
				.addOrReplaceChild("cube_r5",
						CubeListBuilder.create().texOffs(38, 24).addBox(-1.0F, -14.0F, 0.5F, 3.0F, 6.0F, 6.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, -2.5F, 7.4F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(56, 11).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 6.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.7089F, -14.769F, 10.9F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r7 = bone.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(56, 0).addBox(-1.5F, -6.0F, -2.5F, 3.0F, 6.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.7089F, -14.269F, 3.5F, 0.0F, 0.0F, 0.9599F));

		PartDefinition cube_r8 = bone
				.addOrReplaceChild("cube_r8",
						CubeListBuilder.create().texOffs(38, 0).addBox(-1.0F, -14.0F, 0.5F, 3.0F, 6.0F, 6.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
		this.main.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.main.xRot = headPitch / (180F / (float) Math.PI);
	}
}