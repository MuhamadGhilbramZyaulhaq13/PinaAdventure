package com.pina.adventure;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;

public class PinaAdventure extends ApplicationAdapter {

    private ModelBatch modelBatch;
    private PerspectiveCamera camera;
    private Environment environment;

    private Model groundModel;
    private Model trunkModel;
    private Model leavesModel;

    private ModelInstance ground;

    private ModelInstance tree1Trunk;
    private ModelInstance tree1Leaves;

    private ModelInstance tree2Trunk;
    private ModelInstance tree2Leaves;

    private ModelInstance tree3Trunk;
    private ModelInstance tree3Leaves;

    private ModelInstance tree4Trunk;
    private ModelInstance tree4Leaves;

    private ModelInstance tree5Trunk;
    private ModelInstance tree5Leaves;
    private Model pinaBodyModel;
    private ModelInstance pinaBody;
    private Model pinaHeadModel;
    private ModelInstance pinaHead;
    private Model pinaEyeModel;

    private ModelInstance pinaLeftEye;
    private ModelInstance pinaRightEye;



    @Override
    public void create() {

        // ==================================================
        // 1. MODEL BATCH
        // ==================================================

        modelBatch = new ModelBatch();


        // ==================================================
        // 2. CAMERA
        // ==================================================

        camera = new PerspectiveCamera(
            67,
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
        );

        camera.position.set(12f, 10f, 14f);

        camera.lookAt(
            0f,
            0f,
            0f
        );

        camera.near = 0.1f;
        camera.far = 100f;

        camera.update();


        // ==================================================
        // 3. LIGHT
        // ==================================================

        environment = new Environment();

        environment.set(
            ColorAttribute.createAmbientLight(
                1f,
                1f,
                1f,
                1f
            )
        );

        environment.add(
            new DirectionalLight().set(
                Color.WHITE,
                -1f,
                -0.8f,
                -0.5f
            )
        );


        // ==================================================
        // 4. MODEL BUILDER
        // ==================================================

        ModelBuilder modelBuilder = new ModelBuilder();


        // ==================================================
        // 5. GROUND MODEL
        // ==================================================

        Material groundMaterial = new Material(
            ColorAttribute.createDiffuse(
                new Color(
                    0.25f,
                    0.65f,
                    0.20f,
                    1f
                )
            )
        );

        groundModel = modelBuilder.createBox(
            20f,
            0.2f,
            20f,
            groundMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );

        ground = new ModelInstance(
            groundModel,
            0f,
            -1.1f,
            0f
        );


        // ==================================================
        // 6. TREE TRUNK MODEL
        // ==================================================

        Material trunkMaterial = new Material(
            ColorAttribute.createDiffuse(
                new Color(
                    0.35f,
                    0.18f,
                    0.07f,
                    1f
                )
            )
        );

        trunkModel = modelBuilder.createCylinder(
            1f,
            4f,
            1f,
            16,
            trunkMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );


        // ==================================================
        // 7. TREE LEAVES MODEL
        // ==================================================

        Material leavesMaterial = new Material(
            ColorAttribute.createDiffuse(
                new Color(
                    0.08f,
                    0.50f,
                    0.12f,
                    1f
                )
            )
        );

        leavesModel = modelBuilder.createSphere(
            4f,
            3f,
            4f,
            16,
            16,
            leavesMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );


        // ==================================================
        // 8. TREE 1
        // ==================================================

        tree1Trunk = new ModelInstance(
            trunkModel,
            -5f,
            1f,
            -3f
        );

        tree1Leaves = new ModelInstance(
            leavesModel,
            -5f,
            4f,
            -3f
        );


        // ==================================================
        // 9. TREE 2
        // ==================================================

        tree2Trunk = new ModelInstance(
            trunkModel,
            5f,
            1f,
            -4f
        );

        tree2Leaves = new ModelInstance(
            leavesModel,
            5f,
            4f,
            -4f
        );


        // ==================================================
        // 10. TREE 3
        // ==================================================

        tree3Trunk = new ModelInstance(
            trunkModel,
            7f,
            1f,
            5f
        );

        tree3Leaves = new ModelInstance(
            leavesModel,
            7f,
            4f,
            5f
        );


        // ==================================================
        // 11. TREE 4
        // ==================================================

        tree4Trunk = new ModelInstance(
            trunkModel,
            -7f,
            1f,
            5f
        );

        tree4Leaves = new ModelInstance(
            leavesModel,
            -7f,
            4f,
            5f
        );


        // ==================================================
        // 12. TREE 5
        // ==================================================

        tree5Trunk = new ModelInstance(
            trunkModel,
            0f,
            1f,
            -8f
        );

        tree5Leaves = new ModelInstance(
            leavesModel,
            0f,
            4f,
            -8f
        );

        // ==================================================
        // PINA BODY MATERIAL
        // ==================================================

        Material pinaBodyMaterial = new Material(
            ColorAttribute.createDiffuse(
                new Color(
                    0.75f,
                    0.75f,
                    0.78f,
                    1f
                )
            )
        );
        // ==================================================
        // PINA BODY MODEL
        // ==================================================

        pinaBodyModel = modelBuilder.createBox(
            2f,
            2.5f,
            1.5f,
            pinaBodyMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );
        pinaBody = new ModelInstance(
            pinaBodyModel,
            0f,
            0.25f,
            0f
        );
        // ==================================================
        // PINA HEAD MATERIAL
        // ==================================================

        Material pinaHeadMaterial = new Material(
            ColorAttribute.createDiffuse(
                new Color(
                    0.85f,
                    0.85f,
                    0.88f,
                    1f
                )
            )
        );
        // ==================================================
        // PINA HEAD MODEL
        // ==================================================

        pinaHeadModel = modelBuilder.createBox(
            1.6f,
            1.5f,
            1.4f,
            pinaHeadMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );
        pinaHead = new ModelInstance(
            pinaHeadModel,
            0f,
            2.25f,
            0f
        );
        // ==================================================
        // PINA EYE MATERIAL
        // ==================================================

        Material pinaEyeMaterial = new Material(
            ColorAttribute.createDiffuse(
                Color.BLACK
            )
        );
        // ==================================================
        // PINA EYE MODEL
        // ==================================================

        pinaEyeModel = modelBuilder.createSphere(
            0.35f,
            0.35f,
            0.35f,
            12,
            12,
            pinaEyeMaterial,
            VertexAttributes.Usage.Position
                | VertexAttributes.Usage.Normal
        );
        // ==================================================
        // PINA EYES
        // ==================================================

        pinaLeftEye = new ModelInstance(
            pinaEyeModel,
            -0.45f,
            2.35f,
            0.72f
        );

        pinaRightEye = new ModelInstance(
            pinaEyeModel,
            0.45f,
            2.35f,
            0.72f
        );
    }


    @Override
    public void render() {

        // ==================================================
        // CLEAR SCREEN
        // ==================================================

        Gdx.gl.glViewport(
            0,
            0,
            Gdx.graphics.getWidth(),
            Gdx.graphics.getHeight()
        );

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT
                | GL20.GL_DEPTH_BUFFER_BIT
        );


        // ==================================================
        // CAMERA
        // ==================================================

        camera.update();


        // ==================================================
        // RENDER
        // ==================================================

        modelBatch.begin(camera);


        // Ground
        modelBatch.render(
            ground,
            environment
        );
        modelBatch.render(
            pinaBody,
            environment
        );
        modelBatch.render(
            pinaHead,
            environment
        );
        // Pina Left Eye
        modelBatch.render(
            pinaLeftEye,
            environment
        );

        // Pina Right Eye
        modelBatch.render(
            pinaRightEye,
            environment
        );


        // Tree 1
        modelBatch.render(
            tree1Trunk,
            environment
        );

        modelBatch.render(
            tree1Leaves,
            environment
        );


        // Tree 2
        modelBatch.render(
            tree2Trunk,
            environment
        );

        modelBatch.render(
            tree2Leaves,
            environment
        );


        // Tree 3
        modelBatch.render(
            tree3Trunk,
            environment
        );

        modelBatch.render(
            tree3Leaves,
            environment
        );


        // Tree 4
        modelBatch.render(
            tree4Trunk,
            environment
        );

        modelBatch.render(
            tree4Leaves,
            environment
        );


        // Tree 5
        modelBatch.render(
            tree5Trunk,
            environment
        );

        modelBatch.render(
            tree5Leaves,
            environment
        );


        modelBatch.end();
    }


    @Override
    public void dispose() {

        modelBatch.dispose();

        groundModel.dispose();
        trunkModel.dispose();
        leavesModel.dispose();
        pinaBodyModel.dispose();
        pinaHeadModel.dispose();
        pinaEyeModel.dispose();
    }
}
