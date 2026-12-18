package net.mcreator.yourrequestourproblem.client.model;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelserpent_head extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("your_request_our_problem", "modelserpent_head"), "main");
	public final ModelPart main;
	public final ModelPart head;
	public final ModelPart upper;
	public final ModelPart left_eye;
	public final ModelPart right_eye;
	public final ModelPart shell;
	public final ModelPart lower;
	public final ModelPart back;

	public Modelserpent_head(ModelPart root) {
		super(root);
		this.main = root.getChild("main");
		this.head = this.main.getChild("head");
		this.upper = this.head.getChild("upper");
		this.left_eye = this.upper.getChild("left_eye");
		this.right_eye = this.upper.getChild("right_eye");
		this.shell = this.upper.getChild("shell");
		this.lower = this.head.getChild("lower");
		this.back = this.head.getChild("back");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create(), PartPose.offset(0.0F, 20.3333F, 5.0F));
		PartDefinition head = main.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition upper = head.addOrReplaceChild("upper",
				CubeListBuilder.create().texOffs(66, 67).addBox(-8.5F, -10.8659F, -29.5354F, 17.0F, 5.0F, 12.0F, new CubeDeformation(0.125F)).texOffs(32, 166).addBox(-5.0F, -12.8659F, -27.7854F, 4.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
						.texOffs(0, 87).addBox(-5.0F, -14.866F, -17.7855F, 10.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 47).addBox(-9.5F, -10.8659F, -17.7855F, 19.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 26)
						.addBox(-8.5F, -6.3659F, -21.2854F, 17.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(168, 15).addBox(1.0F, -12.8659F, -27.7854F, 4.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 87)
						.addBox(-1.0F, -12.8659F, -22.7854F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(51, 0).mirror().addBox(-8.5F, -13.866F, -19.2855F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(51, 0)
						.addBox(4.5F, -13.866F, -19.2855F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.6667F, -0.3456F, 0.0873F, 0.0F, 0.0F));
		PartDefinition cube_r1 = upper.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 132).addBox(-1.5F, 0.5F, -9.0F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -15.366F, -9.7855F, 0.1309F, -0.1745F, 0.1309F));
		PartDefinition cube_r2 = upper.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(164, 71).addBox(0.0F, -1.0F, -5.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.5F, -13.866F, -3.7854F, 0.1745F, 0.3054F, 0.0F));
		PartDefinition cube_r3 = upper.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(124, 60).addBox(5.5F, 0.0F, -2.5F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(94, 120).addBox(-9.5F, 0.0F, -2.5F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -10.3659F, -15.2855F, -0.1309F, 0.0F, 0.0F));
		PartDefinition cube_r4 = upper.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(46, 120).addBox(-8.5F, -0.5F, -13.0F, 17.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -5.8659F, -15.2855F, 0.0436F, 0.0F, 0.0F));
		PartDefinition cube_r5 = upper.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(162, 92).addBox(-5.0F, -1.0F, -5.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, -13.866F, -3.7854F, 0.1745F, -0.3054F, 0.0F));
		PartDefinition cube_r6 = upper.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(128, 38).addBox(-1.5F, 0.5F, -9.0F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, -15.366F, -9.7855F, 0.1309F, 0.1745F, -0.1309F));
		PartDefinition left_eye = upper.addOrReplaceChild("left_eye", CubeListBuilder.create(), PartPose.offset(4.5F, -11.8659F, -3.7854F));
		PartDefinition left_eye_r1 = left_eye.addOrReplaceChild("left_eye_r1", CubeListBuilder.create().texOffs(106, 60).mirror().addBox(-4.0F, 0.0F, 3.5F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(6.0F, 4.5F, -2.5F, 0.0F, 0.0F, 1.5708F));
		PartDefinition right_eye = upper.addOrReplaceChild("right_eye", CubeListBuilder.create(), PartPose.offset(-4.5F, -11.8659F, -3.7854F));
		PartDefinition right_eye_r1 = right_eye.addOrReplaceChild("right_eye_r1", CubeListBuilder.create().texOffs(106, 60).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, 4.5F, -2.5F, 0.0F, 0.0F, -1.5708F));
		PartDefinition shell = upper.addOrReplaceChild("shell", CubeListBuilder.create(), PartPose.offset(0.0F, -8.8659F, -15.2855F));
		PartDefinition cube_r7 = shell.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(174, 146).addBox(-1.0F, 1.0F, -1.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.8873F, -4.0727F, -7.4938F, 0.1797F, 0.6361F, 0.6324F));
		PartDefinition cube_r8 = shell.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(175, 142).addBox(-2.0F, -0.6F, -1.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.4413F, -3.1427F, -9.818F, 0.2433F, 0.8146F, 0.4809F));
		PartDefinition cube_r9 = shell.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(126, 20).addBox(0.0F, 0.5F, 0.0F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.8873F, -4.0727F, -7.4938F, 0.1481F, -0.1573F, 0.7711F));
		PartDefinition cube_r10 = shell.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(126, 20).addBox(1.5F, -4.0F, 0.0F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.8873F, -4.0727F, -7.4938F, -0.1591F, -0.1462F, 2.3652F));
		PartDefinition cube_r11 = shell.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 107).addBox(-7.0F, -1.0F, -3.0F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -4.5F, -4.0F, 0.2182F, 0.2618F, 0.3927F));
		PartDefinition cube_r12 = shell.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(112, 26).addBox(2.0F, -0.5F, -4.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.8873F, -4.0727F, -7.4938F, 0.9979F, -0.1704F, 2.1232F));
		PartDefinition cube_r13 = shell.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 163).addBox(-1.0F, -1.0F, -11.0F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -4.5F, -4.0F, 0.2242F, 0.3469F, 0.4128F));
		PartDefinition cube_r14 = shell.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(170, 127).addBox(-2.0F, -1.0F, -3.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -4.5F, -4.0F, 0.2621F, 0.6318F, -0.1783F));
		PartDefinition cube_r15 = shell.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 163).mirror().addBox(-4.0F, -1.0F, -11.0F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-6.0F, -4.5F, -4.0F, 0.2242F, -0.3469F, -0.4128F));
		PartDefinition cube_r16 = shell.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(66, 84).addBox(2.2532F, 0.4759F, 1.1776F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -8.0F, -4.0F, 0.0945F, -0.0999F, -0.0543F));
		PartDefinition cube_r17 = shell.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(112, 26).addBox(-5.0F, -0.5F, -4.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.8873F, -4.0727F, -7.4938F, 0.9979F, 0.1704F, -2.1232F));
		PartDefinition cube_r18 = shell.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(174, 146).mirror().addBox(-3.0F, 1.0F, -1.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-9.8873F, -4.0727F, -7.4938F, 0.1797F, -0.6361F, -0.6324F));
		PartDefinition cube_r19 = shell.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(174, 141).mirror().addBox(-2.0F, -0.6F, -1.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-7.4413F, -3.1427F, -9.818F, 0.2433F, -0.8146F, -0.4809F));
		PartDefinition cube_r20 = shell.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(126, 20).mirror().addBox(-5.5F, -4.0F, 0.0F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-9.8873F, -4.0727F, -7.4938F, -0.1591F, 0.1462F, -2.3652F));
		PartDefinition cube_r21 = shell.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(126, 20).mirror().addBox(-4.0F, 0.5F, 0.0F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-9.8873F, -4.0727F, -7.4938F, 0.1481F, 0.1573F, -0.7711F));
		PartDefinition cube_r22 = shell.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 107).mirror().addBox(1.0F, -1.0F, -3.0F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-6.0F, -4.5F, -4.0F, 0.2182F, -0.2618F, -0.3927F));
		PartDefinition cube_r23 = shell.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(162, 80).addBox(2.3F, -1.0F, -11.0F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -4.5F, -4.0F, 0.2122F, 0.1221F, -0.3092F));
		PartDefinition cube_r24 = shell.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(0, 163).addBox(-7.3F, -1.0F, -11.0F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -4.5F, -4.0F, 0.2122F, -0.1221F, 0.3092F));
		PartDefinition cube_r25 = shell.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(170, 117).addBox(-3.0F, -1.0F, -3.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -4.5F, -4.0F, 0.2621F, -0.6318F, 0.1783F));
		PartDefinition cube_r26 = shell.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(74, 0).addBox(-8.2532F, 0.4759F, 1.1776F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -8.0F, -4.0F, 0.0945F, 0.0999F, 0.0543F));
		PartDefinition lower = head.addOrReplaceChild("lower",
				CubeListBuilder.create().texOffs(0, 67).addBox(-8.0F, 0.0F, -28.0F, 16.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(118, 84).addBox(-3.0F, 3.0F, -27.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(70, 45)
						.addBox(-9.0F, 0.0F, -11.0F, 18.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(70, 26).addBox(-5.0F, 4.0F, -11.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-7.0F, -3.0F, -27.0F, 14.0F, 3.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -1.3333F, -0.3456F));
		PartDefinition back = head.addOrReplaceChild("back",
				CubeListBuilder.create().texOffs(70, 26).addBox(-5.0F, 2.0F, -1.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(106, 105).addBox(-7.0F, -2.0F, -4.0F, 14.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(52, 105)
						.addBox(-10.0F, -15.6F, -4.0F, 20.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(116, 156).addBox(-5.0F, -15.6F, 3.0F, 10.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(116, 140)
						.addBox(6.5F, -7.6F, -4.0F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(102, 171).addBox(-9.5F, -7.6F, -4.0F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.6667F, -0.3456F));
		PartDefinition cube_r27 = back.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(166, 0).addBox(-2.5F, -0.5F, -5.5F, 3.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -1.0F, 2.0F, -0.1327F, -0.0283F, 0.1278F));
		PartDefinition cube_r28 = back.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(164, 56).addBox(-0.5F, -0.5F, -5.5F, 3.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.5F, -1.0F, 2.0F, -0.1327F, 0.0283F, -0.1278F));
		PartDefinition cube_r29 = back.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(70, 158).addBox(-1.5F, -4.0F, 0.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.5F, -6.5F, 0.0F, 0.136F, 0.3039F, 0.111F));
		PartDefinition cube_r30 = back.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(168, 40).addBox(1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.5F, -2.0F, 0.0F, 0.48F, 0.1309F, 0.0873F));
		PartDefinition cube_r31 = back.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(126, 0).addBox(-2.4F, -2.6F, -0.8F, 5.0F, 5.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.4F, -13.0F, -0.7F, 0.5284F, 0.3933F, -0.168F));
		PartDefinition cube_r32 = back.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(80, 140).addBox(-1.0F, -6.5F, 0.0F, 3.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.5F, -6.5F, 0.0F, 0.2548F, 0.0508F, 0.0426F));
		PartDefinition cube_r33 = back.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(134, 120).addBox(-1.6F, -0.6F, -7.6F, 3.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.7238F, -25.1529F, 16.8489F, 0.3975F, 0.3933F, -0.168F));
		PartDefinition cube_r34 = back.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(0, 125).addBox(-2.6F, -2.6F, -0.8F, 5.0F, 5.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.4F, -13.0F, -0.7F, 0.5284F, -0.3933F, 0.168F));
		PartDefinition cube_r35 = back.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(134, 138).addBox(-1.4F, -0.6F, -7.6F, 3.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.7238F, -25.1529F, 16.8489F, 0.3975F, -0.3933F, 0.168F));
		PartDefinition cube_r36 = back.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(0, 145).addBox(-2.0F, -6.5F, 0.0F, 3.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5F, -6.5F, 0.0F, 0.2548F, -0.0508F, -0.0426F));
		PartDefinition cube_r37 = back.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(150, 156).addBox(-2.5F, -4.0F, 0.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5F, -6.5F, 0.0F, 0.136F, -0.3039F, -0.111F));
		PartDefinition cube_r38 = back.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(168, 27).addBox(-4.5F, -1.5F, -1.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5F, -2.0F, 0.0F, 0.48F, -0.1309F, -0.0873F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

		this.main.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.main.xRot = headPitch / (180F / (float) Math.PI);
	}
}